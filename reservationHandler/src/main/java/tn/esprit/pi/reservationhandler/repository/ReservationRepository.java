package tn.esprit.pi.reservationhandler.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.pi.reservationhandler.entities.Reservation;
import tn.esprit.pi.reservationhandler.entities.Reservation.ReservationStatus;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, String> {

    List<Reservation> findByUserId(String userId);

    List<Reservation> findByEventId(String eventId);

    List<Reservation> findByStatus(ReservationStatus status);

    @Query("SELECT r FROM Reservation r WHERE r.userId = :userId AND r.eventId = :eventId AND r.status = :status")
    Optional<Reservation> findByUserIdAndEventIdAndStatus(
            @Param("userId") String userId,
            @Param("eventId") String eventId,
            @Param("status") ReservationStatus status
    );

    @Query("SELECT COALESCE(SUM(r.seatCount), 0) FROM Reservation r WHERE r.eventId = :eventId AND r.status = 'CONFIRMED'")
    Integer countConfirmedSeatsByEventId(@Param("eventId") String eventId);

    boolean existsByUserIdAndEventIdAndStatus(String userId, String eventId, ReservationStatus status);
}
