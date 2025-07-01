package tn.esprit.pi.infrastructus_ms;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import tn.esprit.pi.infrastructus_ms.entities.Infrastructure;
import tn.esprit.pi.infrastructus_ms.entities.Reservation;
import tn.esprit.pi.infrastructus_ms.mappers.ReservationMapper;
import tn.esprit.pi.infrastructus_ms.repositories.InfrastructureRepository;
import tn.esprit.pi.infrastructus_ms.repositories.ReservationRepository;
import tn.esprit.pi.infrastructus_ms.services.IReservationServiceImpl;
import tn.starter.shared.common.dto.InfrastructureDTO;
import tn.starter.shared.common.dto.ReservationDTO;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class ReservationServiceImplTest {

    @Mock
    private ReservationRepository reservationRepository;

    @Mock
    private ReservationMapper mapper;

    @Mock
    private InfrastructureRepository infrastructureRepository;

    @InjectMocks
    private IReservationServiceImpl reservationService;

    private Reservation reservation;
    private ReservationDTO reservationDTO;
    private Infrastructure infrastructure;
    private InfrastructureDTO infrastructureDTO;

    @BeforeEach
    void setUp() throws Exception {
        MockitoAnnotations.openMocks(this);

        infrastructure = Infrastructure.builder()
                .nom("Stade")
                .type("Stade")
                .localisation("Tunis")
                .disponible(true)
                .build();

        infrastructureDTO = new InfrastructureDTO(
                1L, "Stade", "Stade", "Tunis", true,
                LocalDateTime.now(), LocalDateTime.now()
        );

        reservation = Reservation.builder()
                .email("test@example.com")
                .reservationDate(LocalDate.now())
                .startDate(LocalDate.now().plusDays(1))
                .endDate(LocalDate.now().plusDays(2))
                .status("PENDING")
                .infrastructure(infrastructure)
                .build();

        reservationDTO = new ReservationDTO(
                1L,
                LocalDate.now().plusDays(1),
                LocalDate.now().plusDays(2),
                LocalDateTime.now(),
                "PENDING",
                "test@example.com",
                infrastructureDTO,
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        // Mock mapping behavior
        when(mapper.toEntity(any(ReservationDTO.class))).thenReturn(reservation);
        when(mapper.toDto(any(Reservation.class))).thenReturn(reservationDTO);

        // Inject mocks into superclass fields if needed
        Field mapperField = IReservationServiceImpl.class.getSuperclass().getDeclaredField("mapper");
        mapperField.setAccessible(true);
        mapperField.set(reservationService, mapper);

        Field repositoryField = IReservationServiceImpl.class.getSuperclass().getDeclaredField("repository");
        repositoryField.setAccessible(true);
        repositoryField.set(reservationService, reservationRepository);

        Field infraRepoField = IReservationServiceImpl.class.getDeclaredField("infrastructureRepository");
        infraRepoField.setAccessible(true);
        infraRepoField.set(reservationService, infrastructureRepository);
    }

    // CREATE
    @Test
    void testCreateReservation() {
        when(reservationRepository.save(any())).thenReturn(reservation);
        ReservationDTO saved = reservationService.add(reservationDTO);
        assertNotNull(saved);
        assertEquals("test@example.com", saved.email());
    }

    // READ
    @Test
    void testFindById() {
        when(reservationRepository.findById(1L)).thenReturn(Optional.of(reservation));
        when(mapper.toDto(reservation)).thenReturn(reservationDTO);
        ReservationDTO found = reservationService.retrieveById(1L);
        assertNotNull(found);
        assertEquals(1L, found.id());
    }

    // UPDATE
    @Test
    void testUpdateReservation() {
        Reservation updated = Reservation.builder()
                .email("updated@example.com")
                .reservationDate(LocalDate.now())
                .startDate(LocalDate.now().plusDays(2))
                .endDate(LocalDate.now().plusDays(3))
                .status("APPROVED")
                .infrastructure(infrastructure)
                .build();

        ReservationDTO updatedDTO = new ReservationDTO(
                1L,
                LocalDate.now().plusDays(2),
                LocalDate.now().plusDays(3),
                LocalDateTime.now(),
                "APPROVED",
                "updated@example.com",
                infrastructureDTO,
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        when(reservationRepository.findById(1L)).thenReturn(Optional.of(reservation));
        when(reservationRepository.save(any())).thenReturn(updated);
        when(mapper.toDto(any(Reservation.class))).thenReturn(updatedDTO);
        // FIX: Mock infrastructure lookup
        when(infrastructureRepository.findById(1L)).thenReturn(Optional.of(infrastructure));

        doAnswer(invocation -> {
            ReservationDTO dto = invocation.getArgument(0);
            Reservation entity = invocation.getArgument(1);
            entity.setEmail(dto.email());
            entity.setStartDate(dto.startDate());
            entity.setEndDate(dto.endDate());
            entity.setStatus(dto.status());
            return null;
        }).when(mapper).updateEntityFromDto(any(ReservationDTO.class), any(Reservation.class));

        ReservationDTO result = reservationService.update(updatedDTO);
        assertEquals("updated@example.com", result.email());
        assertEquals("APPROVED", result.status());
    }

    // DELETE
    @Test
    void testDeleteReservation() {
        when(reservationRepository.findById(1L)).thenReturn(Optional.of(reservation));
        doNothing().when(reservationRepository).deleteById(1L);
        assertDoesNotThrow(() -> reservationService.delete(1L));
        verify(reservationRepository, times(1)).deleteById(1L);
    }

    // Add more tests as needed...
}
