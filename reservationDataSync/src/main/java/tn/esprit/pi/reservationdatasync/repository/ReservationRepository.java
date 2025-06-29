package tn.esprit.pi.reservationdatasync.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.pi.reservationdatasync.document.ReservationDocument;

import java.util.Optional;

@Repository
public interface ReservationRepository extends MongoRepository<ReservationDocument, String> {

    Optional<ReservationDocument> findByReservationId(String reservationId);

    boolean existsByReservationId(String reservationId);
}
