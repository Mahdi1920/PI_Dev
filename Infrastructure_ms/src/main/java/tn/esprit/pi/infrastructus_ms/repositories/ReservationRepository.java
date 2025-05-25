package tn.esprit.pi.infrastructus_ms.repositories;


import org.springframework.data.jpa.repository.Query;

import tn.esprit.pi.infrastructus_ms.entities.Reservation;
import tn.starter.shared.jpa.repositories.BaseRepository;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends BaseRepository<Reservation, Long> {
    
    List<Reservation> findByUserId(String userId);
    
    List<Reservation> findByStatus(String status);
    
    List<Reservation> findByInfrastructureId(Long infrastructureId);
    
    @Query("SELECT r FROM Reservation r WHERE r.infrastructure.id = ?1 AND ((r.startDate <= ?3 AND r.endDate >= ?2) OR (r.startDate <= ?2 AND r.endDate >= ?2))")
    List<Reservation> findOverlappingReservations(Long infrastructureId, LocalDate startDate, LocalDate endDate);
    
    List<Reservation> findByUserIdAndStatus(String userId, String status);
}