package tn.esprit.pi.messageriems.controllers;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;
import tn.esprit.pi.messageriems.entities.Message;
import tn.esprit.pi.messageriems.servicesInterfaces.messageInterface;
import tn.starter.shared.common.dto.MessageDTO;
import tn.starter.shared.mongo.controllers.GenericController;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/messages")
public class messageController extends GenericController<MessageDTO, String> {
    /* messageInterface messageService;
    @PostMapping
    public Message sendMessage(@RequestBody Message message) {
        return messageService.sendMessage(message);
    }

    @PutMapping("/{messageId}")
    public ResponseEntity<Message> updateMessage(@PathVariable Long messageId, @RequestParam String newContent) {
        Optional<Message> updated = messageService.updateMessage(messageId, newContent);
        return updated.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{messageId}")
    public ResponseEntity<String> deleteMessage(@PathVariable Long messageId) {
        return messageService.deleteMessage(messageId) ?
                ResponseEntity.ok("Message supprimé") :
                ResponseEntity.notFound().build();
    } */
}
