package tn.esprit.pi.messageriems.ServicesImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tn.esprit.pi.messageriems.entities.Message;
import tn.esprit.pi.messageriems.servicesInterfaces.messageInterface;
import tn.esprit.pi.messageriems.repositories.messageRepository;
import java.time.Instant;
import java.util.List;
@Service
@Slf4j
@RequiredArgsConstructor
public class messageInterfaceImpl implements messageInterface  {


    //@Autowired
    private final messageRepository messageRepsoitory;

   /* public messageInterfaceImpl(messageRepository messageRepsoitory) {
        this.messageRepsoitory = messageRepsoitory;
    } */

    @Override
    public List<Message> getMessagesBetweenUsers(Long userId1, Long userId2) {
        return messageRepsoitory.findConversationBetweenUsers(userId1, userId2);
    }
    public Message saveMessage(Message message) {
        if (message.getTimestamp() == null) {
            message.setTimestamp(Instant.now().toString());
        }
        message.setIsRead(false);;
        return messageRepsoitory.save(message);
    }

    public void markMessagesAsRead(Long receiverId, Long senderId) {
        List<Message> unreadMessages = messageRepsoitory.findByReceiverIdAndSenderIdAndIsReadFalse(receiverId, senderId);
        for (Message message : unreadMessages) {
            message.setIsRead(true);
            messageRepsoitory.save(message);
        }
    }
    public List<Message> getUnreadMessagesForUser(Long receiverId) {
        return messageRepsoitory.findByReceiverIdAndIsReadFalse(receiverId);
    }
    public void markAllMessagesAsRead(Long receiverId) {
        messageRepsoitory.markAllMessagesAsRead(receiverId);
    }

}

