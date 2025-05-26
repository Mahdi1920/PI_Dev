package tn.esprit.pi.infrastructus_ms.controllers;

import tn.esprit.pi.infrastructus_ms.services.IReservationServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.starter.shared.common.dto.ReservationDTO;
import tn.starter.shared.jpa.controllers.GenericController;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController extends GenericController<ReservationDTO,Long> {
    
    private final IReservationServiceImpl reservationService;
    


    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ReservationDTO>> getReservationsByUserId(@PathVariable String userId) {
        return ResponseEntity.ok(reservationService.findByUserId(userId));
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<ReservationDTO>> getReservationsByStatus(@PathVariable String status) {
        return ResponseEntity.ok(reservationService.findByStatus(status));
    }
    
    @GetMapping("/infrastructure/{infrastructureId}")
    public ResponseEntity<List<ReservationDTO>> getReservationsByInfrastructureId(@PathVariable Long infrastructureId) {
        return ResponseEntity.ok(reservationService.findByInfrastructureId(infrastructureId));
    }
    
    @GetMapping("/user/{userId}/status/{status}")
    public ResponseEntity<List<ReservationDTO>> getReservationsByUserIdAndStatus(
            @PathVariable String userId,
            @PathVariable String status) {
        return ResponseEntity.ok(reservationService.findByUserIdAndStatus(userId, status));
    }
    
    @PostMapping
    public ResponseEntity<ReservationDTO> createReservation(@Valid @RequestBody ReservationDTO reservationDTO) {
        return new ResponseEntity<>(reservationService.save(reservationDTO), HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ReservationDTO> updateReservation(
            @PathVariable Long id,
            @Valid @RequestBody ReservationDTO reservationDTO) {
        return ResponseEntity.ok(reservationService.update(id, reservationDTO));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReservation(@PathVariable Long id) {
        reservationService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{infraId}")
    public Integer NbEeservationInfra(@PathVariable Long infraId) {
        return reservationService.NbEeservationInfra(infraId);
    }
}