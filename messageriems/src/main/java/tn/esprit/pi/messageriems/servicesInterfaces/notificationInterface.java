package tn.esprit.pi.messageriems.servicesInterfaces;

import tn.esprit.pi.messageriems.entities.Notification;

import java.util.List;

public interface notificationInterface {
    List<Notification> getUserNotifications(String userId);
    //methode pour envoyer notification après chaque action (by kafken) ou bien : je fais un web service mtaa add notification, pour que mes amis à chaque ajout il fait appel à ce web service

    String deleteNotification(String notificationId);
}
