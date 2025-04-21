package tn.esprit.pi.messageriems.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;
import tn.esprit.pi.messageriems.entities.Notification;
import tn.starter.shared.mongo.repositories.BaseRepository;

import java.util.List;

public interface notificationRepository extends BaseRepository<Notification, String> {
   // List<Notification> findByUserId(String userId);
}
