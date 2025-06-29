package tn.esprit.pi.reservationhandler.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.reservationhandler.dto.ReservationCreateRequest;
import tn.esprit.pi.reservationhandler.dto.ReservationResponse;
import tn.esprit.pi.reservationhandler.service.ReservationService;
import tn.starter.shared.common.utils.KeycloakUtils;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Reservation Handler", description = "API for handling reservation write operations")
public class ReservationController {

    private final ReservationService reservationService;
    private final KeycloakUtils keycloakUtils;

    @PostMapping
    @PreAuthorize("hasAnyRole('USER', 'PARTICIPANT', 'ADMIN')")
    @Operation(summary = "Create a new reservation", description = "Creates a new reservation for an event")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Reservation created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid request data"),
        @ApiResponse(responseCode = "409", description = "Conflict - reservation already exists or not enough seats"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<ReservationResponse> createReservation(
            @Valid @RequestBody ReservationCreateRequest request) {
        
        log.info("Received request to create reservation: {}", request);
        
        // Get current user from token
        String currentUserId = keycloakUtils.getCurrentUserId();
        String currentUserEmail = keycloakUtils.getCurrentUserEmail();
        
        log.info("Current user ID: {}, Email: {}", currentUserId, currentUserEmail);
        
        try {
            ReservationResponse response = reservationService.createReservation(request, currentUserId, currentUserEmail);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            log.error("Error creating reservation: {}", e.getMessage());
            throw e;
        }
    }

    @PutMapping("/{id}/confirm")
    @PreAuthorize("hasAnyRole('USER', 'PARTICIPANT', 'ADMIN')")
    @Operation(summary = "Confirm a reservation", description = "Confirms a pending reservation")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Reservation confirmed successfully"),
        @ApiResponse(responseCode = "404", description = "Reservation not found"),
        @ApiResponse(responseCode = "409", description = "Reservation already confirmed or cancelled"),
        @ApiResponse(responseCode = "403", description = "User not authorized to confirm this reservation"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<ReservationResponse> confirmReservation(@PathVariable String id) {
        
        log.info("Received request to confirm reservation with ID: {}", id);
        
        // Get current user from token
        String currentUserId = keycloakUtils.getCurrentUserId();
        
        try {
            ReservationResponse response = reservationService.confirmReservation(id, currentUserId);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error confirming reservation: {}", e.getMessage());
            throw e;
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'PARTICIPANT', 'ADMIN')")
    @Operation(summary = "Cancel a reservation", description = "Cancels an existing reservation")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Reservation cancelled successfully"),
        @ApiResponse(responseCode = "404", description = "Reservation not found"),
        @ApiResponse(responseCode = "409", description = "Reservation already cancelled"),
        @ApiResponse(responseCode = "403", description = "User not authorized to cancel this reservation"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<Void> cancelReservation(@PathVariable String id) {
        
        log.info("Received request to cancel reservation with ID: {}", id);
        
        // Get current user from token
        String currentUserId = keycloakUtils.getCurrentUserId();
        
        try {
            reservationService.cancelReservation(id, currentUserId);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            log.error("Error cancelling reservation: {}", e.getMessage());
            throw e;
        }
    }
}
