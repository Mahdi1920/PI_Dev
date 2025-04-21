package tn.esprit.pi.messageriems.servicesInterfaces;

import tn.esprit.pi.messageriems.entities.Notification;
import tn.starter.shared.common.dto.MessageDTO;
import tn.starter.shared.common.dto.NotificationDTO;
import tn.starter.shared.mongo.services.IGenericService;

import java.util.List;

public interface notificationInterface extends IGenericService<NotificationDTO, String> {
   // List<Notification> getUserNotifications(String userId);
    //methode pour envoyer notification après chaque action (by kafken) ou bien : je fais un web service mtaa add notification, pour que mes amis à chaque ajout il fait appel à ce web service

    //String deleteNotification(String notificationId);
}
