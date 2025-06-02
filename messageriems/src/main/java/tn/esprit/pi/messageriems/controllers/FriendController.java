package tn.esprit.pi.messageriems.controllers;
import java.util.List;
import java.util.Map;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.pi.messageriems.ServicesImpl.friendInterfaceImpl;
import tn.esprit.pi.messageriems.entities.User;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/friends")
//@CrossOrigin(origins = "http://localhost:4200")
public class FriendController {
    private final friendInterfaceImpl friendService;

//    public FriendController(friendInterfaceImpl friendService) {
//        this.friendService = friendService;
//    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<User>> getFriends(@PathVariable Long userId) {
        try {
            List<User> friends = friendService.getFriends(userId);
            System.out.println("Returning friends for user " + userId + ": " + friends);
            return ResponseEntity.ok(friends);
        } catch (Exception e) {
            System.out.println("Error fetching friends for user " + userId + ": " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @PostMapping("/{userId}/add")
    public ResponseEntity<Void> addFriend(
            @PathVariable Long userId,
            @RequestBody Map<String, Long> request) {
        try {
            Long friendId = request.get("friendId");
            if (friendId == null) {
                System.out.println("Invalid friendId in add friend request for user " + userId);
                return ResponseEntity.badRequest().build();
            }
            friendService.addFriend(userId, friendId);
            System.out.println("Added friend " + friendId + " for user " + userId);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            System.out.println("Error adding friend for user " + userId + ": " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @DeleteMapping("/{userId}/remove/{friendId}")
    public ResponseEntity<Void> removeFriend(
            @PathVariable Long userId,
            @PathVariable Long friendId) {
        try {
            friendService.removeFriend(userId, friendId);
            System.out.println("Removed friend " + friendId + " for user " + userId);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            System.out.println("Error removing friend " + friendId + " for user " + userId + ": " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
