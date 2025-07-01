package tn.esprit.pi.reservationreader.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tn.esprit.pi.reservationreader.dto.ReservationResponse;
import tn.esprit.pi.reservationreader.service.ReservationReaderService;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ReservationController.class)
class ReservationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ReservationReaderService reservationReaderService;

    @Autowired
    private ObjectMapper objectMapper;

    private ReservationResponse reservationResponse;

    @BeforeEach
    void setUp() {
        LocalDateTime now = LocalDateTime.now();
        
        reservationResponse = ReservationResponse.builder()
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
    void getReservationById_ShouldReturnReservation_WhenExists() throws Exception {
        // Given
        when(reservationReaderService.getReservationById("res-123")).thenReturn(reservationResponse);

        // When & Then
        mockMvc.perform(get("/api/reservations/{id}", "res-123")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.reservationId").value("res-123"))
                .andExpect(jsonPath("$.eventId").value("event-456"))
                .andExpect(jsonPath("$.userId").value("user-789"))
                .andExpect(jsonPath("$.seatCount").value(2))
                .andExpect(jsonPath("$.status").value("CONFIRMED"))
                .andExpect(jsonPath("$.userEmail").value("test@example.com"))
                .andExpect(jsonPath("$.eventName").value("Test Event"))
                .andExpect(jsonPath("$.totalPrice").value(100.0));
    }

    @Test
    void getReservationById_ShouldReturnNotFound_WhenNotExists() throws Exception {
        // Given
        when(reservationReaderService.getReservationById("non-existent")).thenReturn(null);

        // When & Then
        mockMvc.perform(get("/api/reservations/{id}", "non-existent")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void getAllReservations_ShouldReturnListOfReservations() throws Exception {
        // Given
        List<ReservationResponse> reservations = Arrays.asList(reservationResponse);
        when(reservationReaderService.getAllReservations()).thenReturn(reservations);

        // When & Then
        mockMvc.perform(get("/api/reservations")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].reservationId").value("res-123"))
                .andExpect(jsonPath("$[0].eventId").value("event-456"))
                .andExpect(jsonPath("$[0].userId").value("user-789"));
    }

    @Test
    void getAllReservations_ShouldReturnEmptyList_WhenNoReservations() throws Exception {
        // Given
        when(reservationReaderService.getAllReservations()).thenReturn(Arrays.asList());

        // When & Then
        mockMvc.perform(get("/api/reservations")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$").isEmpty());
    }

    @Test
    void getReservationsByUserId_ShouldReturnUserReservations() throws Exception {
        // Given
        List<ReservationResponse> reservations = Arrays.asList(reservationResponse);
        when(reservationReaderService.getReservationsByUserId("user-789")).thenReturn(reservations);

        // When & Then
        mockMvc.perform(get("/api/reservations/user/{userId}", "user-789")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpected(jsonPath("$[0].userId").value("user-789"));
    }

    @Test
    void getReservationsByEventId_ShouldReturnEventReservations() throws Exception {
        // Given
        List<ReservationResponse> reservations = Arrays.asList(reservationResponse);
        when(reservationReaderService.getReservationsByEventId("event-456")).thenReturn(reservations);

        // When & Then
        mockMvc.perform(get("/api/reservations/event/{eventId}", "event-456")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].eventId").value("event-456"));
    }

    @Test
    void getReservationsByStatus_ShouldReturnReservationsWithStatus() throws Exception {
        // Given
        List<ReservationResponse> reservations = Arrays.asList(reservationResponse);
        when(reservationReaderService.getReservationsByStatus("CONFIRMED")).thenReturn(reservations);

        // When & Then
        mockMvc.perform(get("/api/reservations/status/{status}", "CONFIRMED")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].status").value("CONFIRMED"));
    }

    @Test
    void getReservationsByUserIdAndEventId_ShouldReturnFilteredReservations() throws Exception {
        // Given
        List<ReservationResponse> reservations = Arrays.asList(reservationResponse);
        when(reservationReaderService.getReservationsByUserIdAndEventId("user-789", "event-456"))
                .thenReturn(reservations);

        // When & Then
        mockMvc.perform(get("/api/reservations/user/{userId}/event/{eventId}", "user-789", "event-456")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].userId").value("user-789"))
                .andExpected(jsonPath("$[0].eventId").value("event-456"));
    }

    @Test
    void getReservationsByEventIdAndStatus_ShouldReturnFilteredReservations() throws Exception {
        // Given
        List<ReservationResponse> reservations = Arrays.asList(reservationResponse);
        when(reservationReaderService.getReservationsByEventIdAndStatus("event-456", "CONFIRMED"))
                .thenReturn(reservations);

        // When & Then
        mockMvc.perform(get("/api/reservations/event/{eventId}/status/{status}", "event-456", "CONFIRMED")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpected(jsonPath("$[0].eventId").value("event-456"))
                .andExpected(jsonPath("$[0].status").value("CONFIRMED"));
    }

    @Test
    void invalidEndpoint_ShouldReturn404() throws Exception {
        // When & Then
        mockMvc.perform(get("/api/reservations/invalid-endpoint")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }
}
