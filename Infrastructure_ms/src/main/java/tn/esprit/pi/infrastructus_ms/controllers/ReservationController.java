package tn.esprit.pi.infrastructus_ms.controllers;

import tn.esprit.pi.infrastructus_ms.services.IReservationServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import tn.starter.shared.common.dto.DashboardStatsDTO;
import tn.starter.shared.common.dto.InfrastructureStatsDTO;
import tn.starter.shared.common.dto.MonthlyStatsDTO;
import tn.starter.shared.common.dto.ReservationDTO;
import tn.starter.shared.common.dto.ReservedDatesDTO;
import tn.starter.shared.jpa.controllers.GenericController;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController extends GenericController<ReservationDTO,Long> {
    
    private final IReservationServiceImpl reservationService;
    


    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<ReservationDTO>> getReservationsByStatus(@PathVariable String status) {
        return ResponseEntity.ok(reservationService.findByStatus(status));
    }
    
    @GetMapping("/infrastructure/{infrastructureId}")
    public ResponseEntity<List<ReservationDTO>> getReservationsByInfrastructureId(@PathVariable Long infrastructureId) {
        return ResponseEntity.ok(reservationService.findByInfrastructureId(infrastructureId));
    }
    
    @GetMapping("/user/{email}")
    public ResponseEntity<List<ReservationDTO>> getReservationsByEmail(@PathVariable String email) {
        return ResponseEntity.ok(reservationService.findByEmail(email));
    }
    

    
    @GetMapping("/user/{email}/status/{status}")
    public ResponseEntity<List<ReservationDTO>> getReservationsByEmailAndStatus(
            @PathVariable String email,
            @PathVariable String status) {
        return ResponseEntity.ok(reservationService.findByEmailAndStatus(email, status));
    }
    
    @PostMapping
    public ResponseEntity<ReservationDTO> createReservation(@Valid @RequestBody ReservationDTO reservationDTO) {
        return new ResponseEntity<>(reservationService.save(reservationDTO), HttpStatus.CREATED);
    }
    
    @PutMapping
    public ResponseEntity<ReservationDTO> updateReservation(
          
            @Valid @RequestBody ReservationDTO reservationDTO) {
        return ResponseEntity.ok(reservationService.update(reservationDTO));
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
    
    @GetMapping("/infrastructure/{infrastructureId}/reserved-dates")
    public ResponseEntity<List<ReservedDatesDTO>> getReservedDates(@PathVariable Long infrastructureId) {
        return ResponseEntity.ok(reservationService.getReservedDates(infrastructureId));
    }
    
    @PutMapping("/{id}/approve")
    public ResponseEntity<ReservationDTO> approveReservation(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.approveReservation(id));
    }

    @GetMapping("/stats/top-infrastructures")
    public ResponseEntity<List<InfrastructureStatsDTO>> getTopInfrastructuresStats() {
        return ResponseEntity.ok(reservationService.getTopInfrastructuresStats());
    }

    @GetMapping("/stats/monthly")
    public ResponseEntity<List<MonthlyStatsDTO>> getMonthlyStats() {
        return ResponseEntity.ok(reservationService.getMonthlyStats());
    }

    @GetMapping("/stats/dashboard")
    public ResponseEntity<DashboardStatsDTO> getDashboardStats() {
        return ResponseEntity.ok(reservationService.getDashboardStats());
    }
}