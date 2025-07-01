package tn.esprit.pi.messageriems.servicesInterfaces;

import tn.esprit.pi.messageriems.entities.Message;
import java.util.List;

public interface messageInterface {

    List<Message> getMessagesBetweenUsers(Long userId1, Long userId2);
    Message saveMessage(Message message);

}