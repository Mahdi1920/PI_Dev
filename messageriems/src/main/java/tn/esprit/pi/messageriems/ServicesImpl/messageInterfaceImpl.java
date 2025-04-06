package tn.esprit.pi.messageriems.ServicesImpl;

import org.springframework.beans.factory.annotation.Autowired;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tn.esprit.pi.messageriems.entities.Message;
import tn.esprit.pi.messageriems.servicesInterfaces.messageInterface;
import tn.esprit.pi.messageriems.repositories.messageRepository;
import tn.starter.shared.common.dto.MessageDTO;
import tn.starter.shared.jpa.services.IGenericServiceImpl;
import java.util.List;
import java.util.Optional;
@AllArgsConstructor
@Service
@Slf4j


public class messageInterfaceImpl extends IGenericServiceImpl<MessageDTO,Message,Long> implements messageInterface{
    /* @Autowired
    public messageRepository messageRepository;
    @Override
    public Message sendMessage(Message message){
        // message.setSentAt(LocalDateTime.now());
        return messageRepository.save(message);
    }

    @Override
    public Optional<Message> updateMessage(Long messageId, String newContent) {
        return messageRepository.findById(messageId).map(message -> {
            message.setContent(newContent);
            return messageRepository.save(message);
        });
    }

    @Override
    public boolean deleteMessage(Long messageId) {
        if (messageRepository.existsById(messageId)) {
            messageRepository.deleteById(messageId);
            return true;
        }
        return false;
    }


    @Override
    public List<Message> getAllMessages() {
        return messageRepository.findAll();
    } */

}

