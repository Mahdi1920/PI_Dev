package tn.esprit.pi.messageriems.controllers;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import tn.esprit.pi.messageriems.servicesInterfaces.notificationInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.pi.messageriems.entities.Notification;
import tn.starter.shared.common.dto.MessageDTO;
import tn.starter.shared.common.dto.NotificationDTO;
import tn.starter.shared.mongo.controllers.GenericController;

import java.util.List;
@RestController
@RequestMapping("/notifications")
public class notificationController extends GenericController<NotificationDTO, String> {
/*notificationInterface notificationService;

    @GetMapping("/{userId}")
    public List<Notification> getUserNotifications(@PathVariable String userId) {
        return notificationService.getUserNotifications(userId);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteNotification(@PathVariable String id) {
        return ResponseEntity.ok(notificationService.deleteNotification(id));
    } */
}