package tn.esprit.pi.messageriems.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.messageriems.entities.GroupChat;
import tn.esprit.pi.messageriems.servicesInterfaces.groupChatInterface;
import tn.starter.shared.common.dto.GroupChatDTO;
import tn.starter.shared.common.dto.MessageDTO;
import tn.starter.shared.mongo.controllers.GenericController;

@RestController
@RequestMapping("/groupChats")
public class groupChatController extends GenericController<GroupChatDTO, String> {

       /* public groupChatInterface groupChatService;

    @PostMapping
    public GroupChat createGroupChat(@RequestBody GroupChat groupChat) {
        return groupChatService.createGroupChat(groupChat);
    }
    @PostMapping("/{groupId}/addMember/{userId}")
    public ResponseEntity<String> addMember(@PathVariable String groupId, @PathVariable String userId) {
        return ResponseEntity.ok(groupChatService.addMember(groupId, userId));
    }
    @DeleteMapping("/{groupId}/removeMember/{userId}")
    public ResponseEntity<String> removeMember(@PathVariable String groupId, @PathVariable String userId) {
        return ResponseEntity.ok(groupChatService.removeMember(groupId, userId));
    } */
}
