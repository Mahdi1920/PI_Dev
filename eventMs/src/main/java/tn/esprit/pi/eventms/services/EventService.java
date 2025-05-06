package tn.esprit.pi.eventms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.pi.eventms.entity.EventEntity;
import tn.starter.shared.common.dto.EventDTO;
import tn.starter.shared.jpa.services.IGenericService;


public interface EventService extends IGenericService<EventDTO, Long> {

    EventEntity addEvent(EventEntity event);
    EventDTO addEvent1(EventEntity event);
}
