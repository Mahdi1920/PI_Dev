package tn.esprit.pi.messageriems.servicesInterfaces;

import tn.esprit.pi.messageriems.entities.Notification;

import java.util.List;

public interface notificationInterface {
    List<Notification> getUserNotifications(String userId);
}
