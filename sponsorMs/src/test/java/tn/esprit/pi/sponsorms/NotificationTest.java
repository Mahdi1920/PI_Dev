package tn.esprit.pi.sponsorms;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import tn.esprit.pi.sponsorms.entities.Notification;
import tn.esprit.pi.sponsorms.repositories.NotificationRepository;
import tn.esprit.pi.sponsorms.services.INotificationServiceImpl;
import tn.starter.shared.common.utils.KeycloakUtils;

import static org.mockito.Mockito.*;
public class NotificationTest {

    @Mock
    private NotificationRepository notificationRepository;
    @Mock
    private SimpMessagingTemplate messagingTemplate;
    @Mock
    private KeycloakUtils keycloakUtils;

    @InjectMocks
    private INotificationServiceImpl notificationService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void sendNotification_shouldCallMessagingTemplate() {
        String userId = "user123";
        Notification notification = new Notification();

        notificationService.sendNotification(userId, notification);

        verify(messagingTemplate).convertAndSendToUser(eq(userId), eq("/notification"), eq(notification));
    }
}