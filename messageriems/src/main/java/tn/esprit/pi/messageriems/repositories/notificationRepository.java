package tn.esprit.pi.messageriems.repositories;

import tn.esprit.pi.messageriems.entities.Notification;

import java.util.List;

public interface notificationRepository extends MongoRepository<Notification, String>{
    List<Notification> findByUserId(String userId);
}
