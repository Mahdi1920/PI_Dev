package tn.esprit.pi.sponsorms.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import tn.esprit.pi.sponsorms.entities.Notification;
import tn.esprit.pi.sponsorms.repositories.NotificationRepository;
import tn.starter.shared.common.utils.KeycloakUtils;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class INotificationServiceImpl implements INotificationInterface{

	private final NotificationRepository notificationRepository;
	private final SimpMessagingTemplate messagingTemplate;
	private final KeycloakUtils keycloakUtils;

	// 🔹 Save and Send Notification in Real-Time
	public void sendNotification(String userId, String message) {
		Notification notification = new Notification();
		notification.setRecipientUserId(userId);
		notification.setMessage(message);
		notificationRepository.save(notification);

		// Send notification via WebSocket
		messagingTemplate.convertAndSend("/topic/notifications/" + userId, notification);
	}

	// 🔹 Get All Notifications for a User
	public List<Notification> getUserNotifications(String userId) {
		return notificationRepository.findByRecipientUserIdOrderByIdDesc(userId);
	}

	// 🔹 Mark Notification as Read
	public void markAsRead(String notificationId) {
		notificationRepository.findById(notificationId).ifPresent(notification -> {
			notification.setRead(true);
			notificationRepository.save(notification);
		});
	}
}
