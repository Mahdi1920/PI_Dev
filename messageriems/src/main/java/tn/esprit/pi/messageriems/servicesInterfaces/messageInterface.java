package tn.esprit.pi.messageriems.servicesInterfaces;
import tn.starter.shared.common.dto.MessageDTO;
import tn.starter.shared.jpa.services.IGenericService;

public interface messageInterface extends IGenericService<MessageDTO, Long>  {
}


/*
     public Message sendMessage(Message message);
    Optional<Message> updateMessage(Long messageId, String newContent);
    boolean deleteMessage(Long messageId);
    List<Message> getAllMessages(); }*/

