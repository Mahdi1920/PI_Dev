package tn.esprit.pi.sponsorms.controllers.v1;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.sponsorms.services.IEventInterface;
import tn.starter.shared.common.dto.EventDTO;
import tn.starter.shared.common.dto.SponsorshipDealDTO;
import tn.starter.shared.mongo.controllers.GenericController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/event")
public class EventController extends GenericController<EventDTO,String> {
	private final IEventInterface eventInterface;

	@GetMapping("/coming")
	public ResponseEntity<Page<EventDTO>> getEventsByOrganiser(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
		Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "startDate"));
		Page<EventDTO> events = eventInterface.getEvents(pageable);
		return ResponseEntity.ok(events);
	}

}