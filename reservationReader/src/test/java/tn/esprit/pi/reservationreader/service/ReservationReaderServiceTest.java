package tn.esprit.pi.reservationreader.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.pi.reservationreader.document.ReservationDocument;
import tn.esprit.pi.reservationreader.dto.ReservationResponse;
import tn.esprit.pi.reservationreader.repository.ReservationRepository;
import tn.esprit.pi.reservationreader.service.impl.ReservationReaderServiceImpl;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReservationReaderServiceTest {

    @Mock
    private ReservationRepository reservationRepository;

    @InjectMocks
    private ReservationReaderServiceImpl reservationReaderService;

    private ReservationDocument reservationDocument;
    private ReservationResponse expectedResponse;

    @BeforeEach
    void setUp() {
        LocalDateTime now = LocalDateTime.now();
        
        reservationDocument = ReservationDocument.builder()
                .reservationId("res-123")
                .eventId("event-456")
                .userId("user-789")
                .seatCount(2)
                .status("CONFIRMED")
                .createdAt(now.minusDays(1))
                .updatedAt(now)
                .userEmail("test@example.com")
                .eventName("Test Event")
                .eventDate(now.plusDays(7))
                .totalPrice(100.0)
                .build();

        expectedResponse = ReservationResponse.builder()
                .reservationId("res-123")
                .eventId("event-456")
                .userId("user-789")
                .seatCount(2)
                .status("CONFIRMED")
                .createdAt(now.minusDays(1))
                .updatedAt(now)
                .userEmail("test@example.com")
                .eventName("Test Event")
                .eventDate(now.plusDays(7))
                .totalPrice(100.0)
                .build();
    }

    @Test
    void getReservationById_ShouldReturnReservation_WhenExists() {
        // Given
        when(reservationRepository.findById("res-123")).thenReturn(Optional.of(reservationDocument));

        // When
        ReservationResponse result = reservationReaderService.getReservationById("res-123");

        // Then
        assertNotNull(result);
        assertEquals(expectedResponse.getReservationId(), result.getReservationId());
        assertEquals(expectedResponse.getEventId(), result.getEventId());
        assertEquals(expectedResponse.getUserId(), result.getUserId());
        assertEquals(expectedResponse.getSeatCount(), result.getSeatCount());
        assertEquals(expectedResponse.getStatus(), result.getStatus());
        assertEquals(expectedResponse.getUserEmail(), result.getUserEmail());
        assertEquals(expectedResponse.getEventName(), result.getEventName());
        assertEquals(expectedResponse.getTotalPrice(), result.getTotalPrice());
        
        verify(reservationRepository, times(1)).findById("res-123");
    }

    @Test
    void getReservationById_ShouldReturnNull_WhenNotExists() {
        // Given
        when(reservationRepository.findById("non-existent")).thenReturn(Optional.empty());

        // When
        ReservationResponse result = reservationReaderService.getReservationById("non-existent");

        // Then
        assertNull(result);
        verify(reservationRepository, times(1)).findById("non-existent");
    }

    @Test
    void getAllReservations_ShouldReturnAllReservations() {
        // Given
        List<ReservationDocument> documents = Arrays.asList(reservationDocument);
        when(reservationRepository.findAll()).thenReturn(documents);

        // When
        List<ReservationResponse> result = reservationReaderService.getAllReservations();

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(expectedResponse.getReservationId(), result.get(0).getReservationId());
        
        verify(reservationRepository, times(1)).findAll();
    }

    @Test
    void getAllReservations_ShouldReturnEmptyList_WhenNoReservations() {
        // Given
        when(reservationRepository.findAll()).thenReturn(Arrays.asList());

        // When
        List<ReservationResponse> result = reservationReaderService.getAllReservations();

        // Then
        assertNotNull(result);
        assertTrue(result.isEmpty());
        
        verify(reservationRepository, times(1)).findAll();
    }

    @Test
    void getReservationsByUserId_ShouldReturnUserReservations() {
        // Given
        List<ReservationDocument> documents = Arrays.asList(reservationDocument);
        when(reservationRepository.findByUserId("user-789")).thenReturn(documents);

        // When
        List<ReservationResponse> result = reservationReaderService.getReservationsByUserId("user-789");

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("user-789", result.get(0).getUserId());
        
        verify(reservationRepository, times(1)).findByUserId("user-789");
    }

    @Test
    void getReservationsByEventId_ShouldReturnEventReservations() {
        // Given
        List<ReservationDocument> documents = Arrays.asList(reservationDocument);
        when(reservationRepository.findByEventId("event-456")).thenReturn(documents);

        // When
        List<ReservationResponse> result = reservationReaderService.getReservationsByEventId("event-456");

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("event-456", result.get(0).getEventId());
        
        verify(reservationRepository, times(1)).findByEventId("event-456");
    }

    @Test
    void getReservationsByStatus_ShouldReturnReservationsWithStatus() {
        // Given
        List<ReservationDocument> documents = Arrays.asList(reservationDocument);
        when(reservationRepository.findByStatus("CONFIRMED")).thenReturn(documents);

        // When
        List<ReservationResponse> result = reservationReaderService.getReservationsByStatus("CONFIRMED");

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("CONFIRMED", result.get(0).getStatus());
        
        verify(reservationRepository, times(1)).findByStatus("CONFIRMED");
    }

    @Test
    void getReservationsByUserIdAndEventId_ShouldReturnFilteredReservations() {
        // Given
        List<ReservationDocument> documents = Arrays.asList(reservationDocument);
        when(reservationRepository.findByUserIdAndEventId("user-789", "event-456")).thenReturn(documents);

        // When
        List<ReservationResponse> result = reservationReaderService.getReservationsByUserIdAndEventId("user-789", "event-456");

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("user-789", result.get(0).getUserId());
        assertEquals("event-456", result.get(0).getEventId());
        
        verify(reservationRepository, times(1)).findByUserIdAndEventId("user-789", "event-456");
    }

    @Test
    void getReservationsByEventIdAndStatus_ShouldReturnFilteredReservations() {
        // Given
        List<ReservationDocument> documents = Arrays.asList(reservationDocument);
        when(reservationRepository.findByEventIdAndStatus("event-456", "CONFIRMED")).thenReturn(documents);

        // When
        List<ReservationResponse> result = reservationReaderService.getReservationsByEventIdAndStatus("event-456", "CONFIRMED");

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("event-456", result.get(0).getEventId());
        assertEquals("CONFIRMED", result.get(0).getStatus());
        
        verify(reservationRepository, times(1)).findByEventIdAndStatus("event-456", "CONFIRMED");
    }
}
