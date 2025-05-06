package tn.esprit.pi.eventms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.pi.eventms.entity.EventEntity;
import tn.esprit.pi.eventms.mapper.EventMapper;
import tn.esprit.pi.eventms.repository.EventRepository;
import tn.starter.shared.common.dto.EventDTO;
import tn.starter.shared.jpa.services.IGenericServiceImpl;



@Service
@RequiredArgsConstructor
public class EventServiceImp extends IGenericServiceImpl<EventDTO, EventEntity,Long> implements EventService{
    private final EventRepository repository;
    private final EventMapper mapper;

    public EventEntity addEvent(EventEntity event) {
        return repository.save(event);
    }

    public EventDTO addEvent1(EventEntity event) {
        return mapper.toDto(repository.save(event));
    }

}
