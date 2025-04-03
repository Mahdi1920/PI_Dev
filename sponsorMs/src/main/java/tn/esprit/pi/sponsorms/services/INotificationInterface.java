package tn.esprit.pi.sponsorms.services;

import tn.esprit.pi.sponsorms.entities.Notification;
import tn.starter.shared.common.dto.NotificationDTO;
import java.util.List;

public interface INotificationInterface {
	List<Notification> getUserNotifications(String userId);
	void sendNotification(String userId, Notification notification);
	void markAsRead(String notificationId);
	void markAllAsRead(String userId);
}
