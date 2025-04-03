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
	public void sendNotification(String userId, Notification notification) {
		log.info("Sending notification to {} with payload {} ",  userId,notification);
		// Send notification via WebSocket
		messagingTemplate.convertAndSendToUser(userId,"/notification"  , notification);
		// save notification after send
		notificationRepository.save(notification);
	}

	// 🔹 Get All Unread Notifications for a User
	public List<Notification> getUserNotifications(String userId) {
		userId= keycloakUtils.getCurrentUserId();
		log.info(userId);
		return notificationRepository.findNotificationByRecipientUserIdAndRead(userId,false);
	}

	// 🔹 Mark Notification as Read
	public void markAsRead(String notificationId) {
		notificationRepository.findById(notificationId).ifPresent(notification -> {
			notification.setRead(true);
			notificationRepository.save(notification);
		});
	}

	@Override
	public void markAllAsRead(String userId) {
		List<Notification> notifications =getUserNotifications(userId);
		log.info("Marking all read notifications from {} ", notifications);
		for(Notification notification:notifications){
			notification.setRead(true);
		}
		notificationRepository.saveAll(notifications);
	}


}
