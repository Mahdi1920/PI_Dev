package tn.esprit.pi.messageriems.ServicesImpl;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.pi.messageriems.repositories.notificationRepository;
import tn.esprit.pi.messageriems.entities.Notification;

import java.util.List;


@AllArgsConstructor
@Service
@Slf4j
public class notificationInterfaceImpl {
    @Autowired
    private notificationRepository notificationRepository;

    public List<Notification> getUserNotifications(String userId) {
        return notificationRepository.findByUserId(userId);
    }

    public String deleteNotification(String notificationId) {
        if (!notificationRepository.existsById(notificationId)) {
            return "Notification non trouvée";
        }
        notificationRepository.deleteById(notificationId);
        return "Notification supprimée avec succès";
    }
}
