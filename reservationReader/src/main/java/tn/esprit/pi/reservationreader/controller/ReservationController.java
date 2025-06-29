package tn.esprit.pi.reservationreader.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.reservationreader.dto.ReservationResponse;
import tn.esprit.pi.reservationreader.service.ReservationService;
import tn.starter.shared.common.utils.KeycloakUtils;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
@Slf4j
public class ReservationController {

    private final ReservationService reservationService;
    private final KeycloakUtils keycloakUtils;

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'PARTICIPANT', 'ADMIN')")
    public ResponseEntity<ReservationResponse> getReservationById(@PathVariable String id) {
        log.info("Getting reservation by ID: {}", id);
        
        String currentUserId = keycloakUtils.getCurrentUserId();
        ReservationResponse reservation = reservationService.getReservationById(id, currentUserId);
        return ResponseEntity.ok(reservation);
    }

    @GetMapping("/my")
    @PreAuthorize("hasAnyRole('USER', 'PARTICIPANT', 'ADMIN')")
    public ResponseEntity<List<ReservationResponse>> getMyReservations() {
        
        String currentUserId = keycloakUtils.getCurrentUserId();
        log.info("Getting reservations for user: {}", currentUserId);
        
        List<ReservationResponse> reservations = reservationService.getReservationsByUserId(currentUserId);
        return ResponseEntity.ok(reservations);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'ORGANISATEUR')")
    public ResponseEntity<List<ReservationResponse>> getAllReservations(
            @RequestParam(required = false) String eventId,
            @RequestParam(required = false) String status) {
        
        log.info("Getting all reservations with filters - eventId: {}, status: {}", eventId, status);
        
        List<ReservationResponse> reservations;
        
        if (eventId != null && status != null) {
            reservations = reservationService.getReservationsByEventIdAndStatus(eventId, status);
        } else if (eventId != null) {
            reservations = reservationService.getReservationsByEventId(eventId);
        } else if (status != null) {
            reservations = reservationService.getReservationsByStatus(status);
        } else {
            reservations = reservationService.getAllReservations();
        }
        
        return ResponseEntity.ok(reservations);
    }
}
