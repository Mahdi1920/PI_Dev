package tn.esprit.pi.eventms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.pi.eventms.entity.EventEntity;
import tn.esprit.pi.eventms.mapper.EventMapper;
import tn.esprit.pi.eventms.repository.EventRepository;
import tn.starter.shared.common.dto.EventsDTO;
import tn.starter.shared.common.utils.KeycloakUtils;
import tn.starter.shared.jpa.services.IGenericServiceImpl;

@Service
@RequiredArgsConstructor
public class EventServiceImp extends IGenericServiceImpl<EventsDTO, EventEntity, Long> implements EventService {
    private final EventRepository repository;
    private final EventMapper mapper;
    private final KeycloakUtils keycloakUtils;

    public EventsDTO prepareEventWithOrganizer(EventsDTO eventDTO) {
        String userId = keycloakUtils.getCurrentUserId();
        String userName = keycloakUtils.getCurrentUserName();
        String userEmail = keycloakUtils.getCurrentUserEmail();

        return new EventsDTO(
                eventDTO.id(),
                eventDTO.title(),
                eventDTO.image(),
                eventDTO.description(),
                eventDTO.startDate(),
                eventDTO.endDate(),
                eventDTO.location(),
                userId != null ? userId : eventDTO.organizerId(),
                userName != null ? userName : eventDTO.organizerName(),
                userEmail != null ? userEmail : eventDTO.organizerEmail()
        );
    }

    public EventsDTO create(EventsDTO eventDTO) {
        // Injecte les infos utilisateur connecté dans le DTO
        EventsDTO eventWithOrganizer = prepareEventWithOrganizer(eventDTO);

        // Convert DTO -> Entity
        EventEntity entity = mapper.toEntity(eventWithOrganizer);

        // Sauvegarde en base
        EventEntity savedEntity = repository.save(entity);

        // Convert Entity -> DTO et retourne
        return mapper.toDto(savedEntity);
    }
}
