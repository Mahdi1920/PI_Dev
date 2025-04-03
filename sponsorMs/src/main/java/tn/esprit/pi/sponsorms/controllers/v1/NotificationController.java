package tn.esprit.pi.sponsorms.controllers.v1;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.sponsorms.entities.Notification;
import tn.esprit.pi.sponsorms.repositories.NotificationRepository;
import tn.esprit.pi.sponsorms.services.INotificationInterface;
import java.security.Principal;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/notifications/")
public class NotificationController {
	private final INotificationInterface notificationService;
	private final NotificationRepository notificationRepository;

	// 🔹 Get User Notifications (secured)
	@GetMapping("{userId}")
	public List<Notification> getUserNotifications(@PathVariable String userId) {
		return notificationService.getUserNotifications(userId);
	}

	// 🔹 Mark as Read
	@PutMapping("{id}/read-one")
	public void markAsRead(@PathVariable String id) {
		notificationService.markAsRead(id);
	}

	@PutMapping("{userId}/read-all")
	public void markAllAsRead(@PathVariable String userId) {
		notificationService.markAllAsRead(userId);
	}

	// 🔹 Test Sending Notification (for debugging)
	@PostMapping("/send/{userId}/{notification}")
	public void sendTestNotification(@PathVariable String userId, @PathVariable Notification notification) {
		notificationService.sendNotification(userId,notification);
	}
}
