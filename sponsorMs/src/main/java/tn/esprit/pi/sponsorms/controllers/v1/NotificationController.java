package tn.esprit.pi.sponsorms.controllers.v1;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.sponsorms.entities.Notification;
import tn.esprit.pi.sponsorms.services.INotificationInterface;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/notifications/")
public class NotificationController {
	private final INotificationInterface notificationService;

	// 🔹 Get User Notifications (secured)
	@GetMapping("{userId}")
	public ResponseEntity<List<Notification>> getUserNotifications(@PathVariable String userId) {
		if (userId.trim().isEmpty()) {
			return ResponseEntity.badRequest().build();  // Return 400 Bad Request if userId is invalid
		}
		List<Notification> notifications = notificationService.getUserNotifications(userId);
		return notifications.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(notifications);
	}

	// 🔹 Mark as Read
	@PutMapping("{id}/read-one")
	public ResponseEntity<Void> markAsRead(@PathVariable String id) {
		if (id.trim().isEmpty()) {
			return ResponseEntity.badRequest().build();  // Return 400 Bad Request if id is invalid
		}
		notificationService.markAsRead(id);
		return ResponseEntity.ok().build();
	}

	@PutMapping("{userId}/read-all")
	public ResponseEntity<Void> markAllAsRead(@PathVariable String userId) {
		if (userId.trim().isEmpty()) {
			return ResponseEntity.badRequest().build();  // Return 400 Bad Request if userId is invalid
		}
		notificationService.markAllAsRead(userId);
		return ResponseEntity.ok().build();
	}
}