package tn.esprit.pi.sponsorms.controllers.v1;

import lombok.RequiredArgsConstructor;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.sponsorms.services.IEventInterface;
import tn.starter.shared.common.dto.EventDTO;
import tn.starter.shared.mongo.controllers.GenericController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/event")
public class EventController extends GenericController<EventDTO,String> {
	private final IEventInterface eventService;

	@PostMapping
	public EventDTO addEvent(@RequestBody EventDTO event) {
		return eventService.addEvent(event);
	}

	@GetMapping("/{eventId}")
	public EventDTO getEventById(@PathVariable String eventId) {
		return eventService.getEventById(eventId);
	}


	@PutMapping("/{dealId}/confirm")
	public String confirmDeal(@PathVariable String dealId) {
		return eventService.confirmDeal(dealId);
	}

	@PutMapping("/{dealId}/reject")
	public String rejectDeal(@PathVariable String dealId) {
		return eventService.rejectDeal(dealId);
	}
}
