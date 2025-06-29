package tn.esprit.pi.reservationreader.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.reservationreader.dto.ReservationResponse;
import tn.esprit.pi.reservationreader.service.ReservationService;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
@Slf4j
public class ReservationController {

    private final ReservationService reservationService;

    @GetMapping("/{id}")
    public ResponseEntity<ReservationResponse> getReservationById(@PathVariable String id) {
        log.info("Getting reservation by ID: {}", id);
        
        ReservationResponse reservation = reservationService.getReservationById(id);
        return ResponseEntity.ok(reservation);
    }

    @GetMapping("/api/getReservations")
    public ResponseEntity<List<ReservationResponse>> getReservations(
            @RequestParam(required = false) String userId,
            @RequestParam(required = false) String eventId,
            @RequestParam(required = false) String status) {
        
        log.info("Getting reservations with filters - userId: {}, eventId: {}, status: {}", 
                userId, eventId, status);
        
        List<ReservationResponse> reservations;
        
        if (userId != null && eventId != null) {
            reservations = reservationService.getReservationsByUserIdAndEventId(userId, eventId);
        } else if (userId != null) {
            reservations = reservationService.getReservationsByUserId(userId);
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
