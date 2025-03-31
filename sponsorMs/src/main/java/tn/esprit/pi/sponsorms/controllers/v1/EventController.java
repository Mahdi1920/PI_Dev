package tn.esprit.pi.sponsorms.controllers.v1;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.sponsorms.services.IEventInterface;
import tn.starter.shared.common.dto.EventDTO;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/event/")
public class EventController {

	private final IEventInterface eventService;

	@PostMapping("")
	public EventDTO addEvent(@RequestBody EventDTO event) {
		return eventService.addEvent(event);
	}
	@GetMapping("{eventId}")
	public EventDTO getEventById(@PathVariable String eventId) {
		return eventService.getEventById(eventId);
	}


}
