package tn.esprit.pi.forumms.controllers;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.forumms.entities.Message;
import tn.esprit.pi.forumms.servicesInterfaces.messageInterface;
import tn.esprit.pi.forumms.servicesInterfaces.posteInterface;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/messages")
public class messageController {
    messageInterface messageInterface;
    @PostMapping
    public Message sendMessage(@RequestBody Message message) {
        return messageInterface.sendMessage(message);
    }
}
