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

	public void sendNotification(String userId, Notification notification) {
		log.info("Sending notification to {} with payload {} ",  userId,notification);
		messagingTemplate.convertAndSendToUser(userId,"/notification"  , notification);
		notificationRepository.save(notification);
	}

	public List<Notification> getUserNotifications(String userId) {
		userId= keycloakUtils.getCurrentUserId();
		return notificationRepository.findNotificationByReceiverUserIdAndRead(userId,false);
	}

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