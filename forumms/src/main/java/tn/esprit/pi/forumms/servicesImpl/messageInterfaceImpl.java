package tn.esprit.pi.forumms.servicesImpl;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tn.esprit.pi.forumms.entities.Message;
import tn.esprit.pi.forumms.servicesInterfaces.messageInterface;
import tn.esprit.pi.forumms.repositories.messageRepository;
import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@Service
@Slf4j
public class messageInterfaceImpl implements messageInterface{
    @Autowired public messageRepository messageRepository;
    @Override
    public Message sendMessage(Message message){
        message.setSentAt(LocalDateTime.now());
        return messageRepository.save(message);
    }
}
