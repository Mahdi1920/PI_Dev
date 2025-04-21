package tn.esprit.pi.messageriems.ServicesImpl;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.pi.messageriems.entities.Message;
import tn.esprit.pi.messageriems.repositories.notificationRepository;
import tn.esprit.pi.messageriems.entities.Notification;
import tn.esprit.pi.messageriems.servicesInterfaces.notificationInterface;
import tn.starter.shared.common.dto.MessageDTO;
import tn.starter.shared.common.dto.NotificationDTO;
import tn.starter.shared.mongo.services.IGenericServiceImpl;

import java.util.List;


@RequiredArgsConstructor
@Service
@Slf4j
public class notificationInterfaceImpl extends IGenericServiceImpl<NotificationDTO, Notification,String> implements notificationInterface {
   /* @Autowired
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
    } */
}
