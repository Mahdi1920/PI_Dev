package tn.esprit.pi.infrastructus_ms.repositories;


import org.springframework.data.jpa.repository.Query;

import tn.esprit.pi.infrastructus_ms.entities.Reservation;
import tn.starter.shared.common.dto.InfrastructureStatsDTO;
import tn.starter.shared.common.dto.MonthlyStatsDTO;
import tn.starter.shared.common.dto.ReservedDatesDTO;
import tn.starter.shared.jpa.repositories.BaseRepository;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends BaseRepository<Reservation, Long> {
    
    
    List<Reservation> findByStatus(String status);
    
    List<Reservation> findByInfrastructureId(Long infrastructureId);
    
    @Query("SELECT r FROM Reservation r WHERE r.infrastructure.id = ?1 AND ((r.startDate <= ?3 AND r.endDate >= ?2) OR (r.startDate <= ?2 AND r.endDate >= ?2))")
    List<Reservation> findOverlappingReservations(Long infrastructureId, LocalDate startDate, LocalDate endDate);
    
    
    @Query("SELECT new tn.starter.shared.common.dto.ReservedDatesDTO(r.startDate, r.endDate) " +
           "FROM Reservation r WHERE r.infrastructure.id = :infrastructureId AND r.status != 'CANCELLED'")
    List<ReservedDatesDTO> findReservedDatesByInfrastructureId(Long infrastructureId);
    
    List<Reservation> findByEmail(String email);
    
    List<Reservation> findByEmailAndStatus(String email, String status);

    @Query("SELECT new tn.starter.shared.common.dto.InfrastructureStatsDTO(" +
           "i.nom, " +
           "COUNT(r), " +
           "CAST(COUNT(r) * 100.0 / (SELECT COUNT(r2) FROM Reservation r2 WHERE r2.status != 'CANCELLED') AS double)) " +
           "FROM Infrastructure i LEFT JOIN i.listeReservation r " +
           "WHERE r.status != 'CANCELLED' " +
           "GROUP BY i.id, i.nom " +
           "ORDER BY COUNT(r) DESC")
    List<InfrastructureStatsDTO> findTopInfrastructuresWithPercentage();

    @Query("SELECT new tn.starter.shared.common.dto.MonthlyStatsDTO(" +
           "i.nom, " +
           "CONCAT(YEAR(r.startDate), '-', MONTH(r.startDate)), " +
           "COUNT(r)) " +
           "FROM Infrastructure i LEFT JOIN i.listeReservation r " +
           "WHERE r.status != 'CANCELLED' " +
           "GROUP BY i.id, i.nom, YEAR(r.startDate), MONTH(r.startDate) " +
           "ORDER BY i.nom, YEAR(r.startDate), MONTH(r.startDate)")
    List<MonthlyStatsDTO> findMonthlyReservationStats();

    long countByStatus(String status);
}