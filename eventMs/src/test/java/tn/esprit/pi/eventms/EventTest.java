package tn.esprit.pi.eventms;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import tn.esprit.pi.eventms.entity.EventEntity;
import tn.esprit.pi.eventms.mapper.EventMapper;
import tn.esprit.pi.eventms.repository.EventRepository;
import tn.esprit.pi.eventms.services.EventServiceImp;
import tn.starter.shared.common.dto.EventDTO;
import tn.starter.shared.common.utils.KeycloakUtils;

import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class EventTest {

    @Mock
    private EventRepository eventRepository;

    @Mock
    private EventMapper eventMapper;

    @Mock
    private KeycloakUtils keycloakUtils;

    @InjectMocks
    private EventServiceImp eventService;

    private EventEntity eventEntity;
    private EventDTO eventDTO;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);

        eventEntity = EventEntity.builder()
                .title("Titre test")
                .image("image.png")
                .description("Description test")
                .startDate(LocalDateTime.now().plusDays(1))
                .endDate(LocalDateTime.now().plusDays(2))
                .location("Paris")
                .organizerId("userId")
                .organizerName("userName")
                .organizerEmail("user@example.com")
                .build();

        eventDTO = new EventDTO(
                1L,
                "Titre test",
                "image.png",
                "Description test",
                eventEntity.getStartDate(),
                eventEntity.getEndDate(),
                "Paris",
                "userId",
                "userName",
                "user@example.com"
        );

        // Mock KeycloakUtils
        when(keycloakUtils.getCurrentUserId()).thenReturn("userId");
        when(keycloakUtils.getCurrentUserName()).thenReturn("userName");
        when(keycloakUtils.getCurrentUserEmail()).thenReturn("user@example.com");
    }

    @Test
    void testCreateEvent() {
        when(eventMapper.toEntity(any(EventDTO.class))).thenReturn(eventEntity);
        when(eventRepository.save(any(EventEntity.class))).thenReturn(eventEntity);
        when(eventMapper.toDto(any(EventEntity.class))).thenReturn(eventDTO);

        EventDTO created = eventService.create(eventDTO);

        assertNotNull(created);
        assertEquals("Titre test", created.title());
        verify(eventRepository, times(1)).save(any(EventEntity.class));
    }

    @Test
    void testPrepareEventWithOrganizer() {
        EventDTO input = new EventDTO(
                null, "Titre", "img.png", "Desc", LocalDateTime.now(), LocalDateTime.now().plusHours(1),
                "Loc", null, null, null);

        EventDTO result = eventService.prepareEventWithOrganizer(input);

        assertEquals("userId", result.organizerId());
        assertEquals("userName", result.organizerName());
        assertEquals("user@example.com", result.organizerEmail());
    }



}