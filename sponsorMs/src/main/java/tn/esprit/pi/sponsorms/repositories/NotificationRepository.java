package tn.esprit.pi.sponsorms.repositories;

import tn.esprit.pi.sponsorms.entities.Notification;
import tn.starter.shared.mongo.repositories.BaseRepository;
import java.util.List;

public interface NotificationRepository extends BaseRepository<Notification, String> {
	List<Notification> findByRecipientUserId(String recipientUserId);
	List<Notification> findByRecipientUserIdOrderByIdDesc(String userId);

	List<Notification> findNotificationByRecipientUserIdAndRead(String recipientUserId,boolean read);
}
