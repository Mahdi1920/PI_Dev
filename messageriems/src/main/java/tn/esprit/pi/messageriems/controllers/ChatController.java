package tn.esprit.pi.messageriems.controllers;

import com.cloudinary.Cloudinary;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.pi.messageriems.ServicesImpl.messageInterfaceImpl;
import tn.esprit.pi.messageriems.entities.Message;
import tn.esprit.pi.messageriems.entities.Status;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/chat")
//@CrossOrigin(origins = "http://localhost:4200")
public class ChatController {
    private final SimpMessagingTemplate simpMessagingTemplate;
    private final messageInterfaceImpl messageServiseImplementation;
    private final Cloudinary cloudinary;

    public ChatController(SimpMessagingTemplate simpMessagingTemplate, messageInterfaceImpl messageServiseImplementation, Cloudinary cloudinary) {
        this.simpMessagingTemplate = simpMessagingTemplate;
        this.messageServiseImplementation = messageServiseImplementation;
        this.cloudinary = cloudinary;
    }
    @MessageMapping("/message")
    @SendTo("/chatroom/public")
    public Message receivePublicMessage(@Payload Message message) {
        System.out.println("[PUBLIC MESSAGE] Received: " + message);
        return message;
    }

    @MessageMapping("/private-message")
    public void receivePrivateMessage(@Payload Message message) {
        if (message.getTimestamp() == null) {
            message.setTimestamp(Instant.now().toString());
        }
        if (message.getStatus() == null) {
            message.setStatus(Status.MESSAGE);
        }

        Message savedMessage = messageServiseImplementation.saveMessage(message);

        simpMessagingTemplate.convertAndSendToUser(
                message.getReceiverName(), "/private", savedMessage
        );
        simpMessagingTemplate.convertAndSendToUser(
                message.getSenderName(), "/private", savedMessage
        );

        System.out.println("[PRIVATE MESSAGE] Saved and sent: " + savedMessage);
    }

    @MessageMapping("/load-conversation")
    public void loadConversation(@Payload ConversationRequest request) {
        Long userId1 = request.getUserId1();
        Long userId2 = request.getUserId2();
        String username = request.getUsername();

        if (userId1 == null || userId2 == null || username == null) {
            System.err.println("[ERROR] Invalid loadConversation request: " + request);
            simpMessagingTemplate.convertAndSendToUser(username, "/private/conversation", List.of());
            return;
        }

        List<Message> conversation = messageServiseImplementation.getMessagesBetweenUsers(userId1, userId2);
        simpMessagingTemplate.convertAndSendToUser(username, "/private/conversation", conversation);

        System.out.println("[LOAD CONVERSATION] Sent to " + username + ": " + conversation.size() + " messages");
    }

    /*@PostMapping("/upload-image")
    public ResponseEntity<String> uploadImage(
        @RequestParam("file") MultipartFile file,
        @RequestParam("senderId") Long senderId,
        @RequestParam("receiverId") Long receiverId,
        @RequestParam("senderName") String senderName,
        @RequestParam("receiverName") String receiverName
    ) {
        try {
            Map uploadResult = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());
            String imageUrl = (String) uploadResult.get("secure_url");

            Message message = new Message();
            message.setSenderId(senderId);
            message.setReceiverId(receiverId);
            message.setSenderName(senderName);
            message.setReceiverName(receiverName);
            message.setMessage(imageUrl);
            message.setStatus(Status.MESSAGE);
            message.setTimestamp(Instant.now().toString());
            message.setIsImage(true);

            Message savedMessage = messageServiseImplementation.saveMessage(message);

            simpMessagingTemplate.convertAndSendToUser(receiverName, "/private", savedMessage);
            simpMessagingTemplate.convertAndSendToUser(senderName, "/private", savedMessage);

            System.out.println("[IMAGE SENT] Message with image URL: " + imageUrl);
            return ResponseEntity.ok("Image sent successfully");
        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Failed to upload image: " + e.getMessage());
        }
    }
*/
   /*  @PostMapping("/unread-count")
    public ResponseEntity<Long> getUnreadMessageCount(@RequestParam("receiverId") Long receiverId) {
        List<Message> unreadMessages = messageServiseImplementation.getUnreadMessagesForUser(receiverId);
        return ResponseEntity.ok((long) unreadMessages.size());
    }

    @PostMapping("/unread-count-by-sender")
    public ResponseEntity<Map<String, Long>> getUnreadCountBySender(@RequestParam("receiverId") Long receiverId) {
        List<Message> unreadMessages = messageServiseImplementation.getUnreadMessagesForUser(receiverId);
        Map<String, Long> grouped = unreadMessages.stream().collect(
            Collectors.groupingBy(
                Message::getSenderName,
                Collectors.counting()
            )
        );
        return ResponseEntity.ok(grouped);
    }

    @PostMapping("/mark-as-read")
    public ResponseEntity<String> markMessagesAsRead(
        @RequestParam("receiverId") Long receiverId,
        @RequestParam(value = "senderId", required = false) String senderId
    ) {
        if ("all".equalsIgnoreCase(senderId)) {
            messageServiseImplementation.markAllMessagesAsRead(receiverId);
        } else if (senderId != null) {
            messageServiseImplementation.markMessagesAsRead(receiverId, Long.parseLong(senderId));
        } else {
            return ResponseEntity.badRequest().body("senderId is required");
        }
        return ResponseEntity.ok("Messages marked as read");
    }*/
}