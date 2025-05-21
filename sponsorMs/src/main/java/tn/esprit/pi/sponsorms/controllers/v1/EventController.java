package tn.esprit.pi.sponsorms.controllers.v1;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.sponsorms.entities.Event;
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
	public ResponseEntity<List<EventDTO>> getEventsByOrganiser() {
		List<EventDTO> events = eventInterface.getEvents();
		return ResponseEntity.ok(events);
	}
	@GetMapping("/{sponsorId}/coming")
	public ResponseEntity<?> getEventsByOrganiser(@PathVariable String sponsorId, @RequestParam(required = false) Integer page, @RequestParam(required = false) Integer size) {
		if (page != null && size != null) {
			Page<EventDTO> events = eventInterface.getEvents(sponsorId,page, size);
			return ResponseEntity.ok(events);
		}
		List<EventDTO> events = eventInterface.getEvents(sponsorId);
		return ResponseEntity.ok(events);
	}


}