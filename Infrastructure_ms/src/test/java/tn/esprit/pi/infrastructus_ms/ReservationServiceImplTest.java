package tn.esprit.pi.infrastructus_ms;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import tn.esprit.pi.infrastructus_ms.entities.Infrastructure;
import tn.esprit.pi.infrastructus_ms.entities.Reservation;
import tn.esprit.pi.infrastructus_ms.repositories.ReservationRepository;
import tn.esprit.pi.infrastructus_ms.services.IReservationService;
import tn.starter.shared.common.dto.InfrastructureDTO;
import tn.starter.shared.common.dto.ReservationDTO;
import tn.starter.shared.common.dto.ReservedDatesDTO;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ReservationServiceImplTest {

    @Mock
    private ReservationRepository reservationRepository;

    @Mock
    private IReservationService reservationService;

    private Reservation reservation;
    private ReservationDTO reservationDTO;
    private Infrastructure infrastructure;
    private InfrastructureDTO infrastructureDTO;

    @BeforeEach
    void setUp() {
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

        when(reservationRepository.findById(1L)).thenReturn(Optional.of(reservation));
        when(reservationRepository.save(any())).thenReturn(updated);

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

    // CUSTOM : getReservedDates
    
}
