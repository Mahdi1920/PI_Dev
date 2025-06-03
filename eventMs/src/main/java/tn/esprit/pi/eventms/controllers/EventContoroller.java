package tn.esprit.pi.eventms.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.starter.shared.common.dto.EventsDTO;
import tn.starter.shared.jpa.controllers.GenericController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/event")
public class EventContoroller extends GenericController<EventsDTO, Long> {



}
