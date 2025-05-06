package tn.esprit.pi.eventms.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.pi.eventms.entity.EventEntity;
import tn.esprit.pi.eventms.services.EventService;
import tn.starter.shared.common.dto.EventDTO;
import tn.starter.shared.jpa.controllers.GenericController;



@RequiredArgsConstructor
@RestController
@RequestMapping("/api/event")
public class EventContoroller extends GenericController<EventDTO, Long> {


    private final EventService eventService;

    @PostMapping("/entity")
    public EventEntity addEvent(@RequestBody EventEntity event) {
        return eventService.addEvent(event);
    }

    @PostMapping("/entity1")
    public EventDTO addEvent1(@RequestBody EventEntity event) {
        return eventService.addEvent1(event);
    }



}
