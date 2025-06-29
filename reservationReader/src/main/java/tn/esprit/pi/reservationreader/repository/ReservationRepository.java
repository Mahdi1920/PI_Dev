package tn.esprit.pi.reservationreader.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.pi.reservationreader.document.ReservationDocument;

import java.util.List;

@Repository
public interface ReservationRepository extends MongoRepository<ReservationDocument, String> {

    List<ReservationDocument> findByUserId(String userId);

    List<ReservationDocument> findByEventId(String eventId);

    List<ReservationDocument> findByStatus(String status);

    List<ReservationDocument> findByUserIdAndEventId(String userId, String eventId);

    List<ReservationDocument> findByEventIdAndStatus(String eventId, String status);
}
