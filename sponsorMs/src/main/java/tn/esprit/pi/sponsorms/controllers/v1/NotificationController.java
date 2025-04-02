package tn.esprit.pi.sponsorms.controllers.v1;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.sponsorms.entities.Notification;
import tn.esprit.pi.sponsorms.repositories.NotificationRepository;
import tn.esprit.pi.sponsorms.services.INotificationInterface;
import java.security.Principal;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/notifications/")
public class NotificationController {
	private final INotificationInterface notificationService;
	private final NotificationRepository notificationRepository;


	// 🔹 Get User Notifications (secured)
	@GetMapping("")
	public List<Notification> getUserNotifications(Principal principal) {
		return notificationService.getUserNotifications(principal.getName());
	}

	// 🔹 Mark as Read
	@PutMapping("/{id}/read")
	public void markAsRead(@PathVariable String id) {
		notificationService.markAsRead(id);
	}

	// 🔹 Test Sending Notification (for debugging)
	@PostMapping("/send")
	public void sendTestNotification(@RequestParam String userId, @RequestParam String message) {
		notificationService.sendNotification(userId, message);
	}
}
