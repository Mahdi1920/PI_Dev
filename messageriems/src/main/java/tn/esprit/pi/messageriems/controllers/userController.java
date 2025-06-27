package tn.esprit.pi.messageriems.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tn.esprit.pi.messageriems.ServicesImpl.userInterfaceImpl;
import tn.esprit.pi.messageriems.entities.User;
import tn.esprit.pi.messageriems.repositories.userRepository;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/User")
//@CrossOrigin(origins = "http://localhost:4200")
public class userController {
    private final userInterfaceImpl userServisesImplementation;
    private final userRepository userRepository;

    public userController(userInterfaceImpl userServisesImplementation, userRepository userRepository) {
        this.userServisesImplementation = userServisesImplementation;
        this.userRepository = userRepository;
    }
    @GetMapping("/GetAllUsers")
    public ResponseEntity<List<User>> getAllUsers() {
        try {
            List<User> users = userServisesImplementation.getAllUsers();
            System.out.println("Returning all users: " + users);
            return ResponseEntity.ok(users);
        } catch (Exception e) {
            System.out.println("Error fetching all users: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    @PostMapping("/AddUser")
    public ResponseEntity<User> addUser(@RequestBody User user) {
        // Check if a user with this keycloakId already exists
        Optional<User> existingUser = userRepository.findByKeycloakId(user.getKeycloakId());
        if (existingUser.isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(existingUser.get());
        }
        User savedUser = userRepository.save(user);
        return ResponseEntity.ok(savedUser);
    }

    @GetMapping("/GetUserByKeycloakId/{keycloakId}")
    public ResponseEntity<User> getUserByKeycloakId(@PathVariable String keycloakId) {
        Optional<User> user = userRepository.findByKeycloakId(keycloakId);
        return user.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    /* @GetMapping("/GetAllUsers")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    } */

    @DeleteMapping("/deleteuser/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        try {
            userServisesImplementation.DeteleteUser(id);
            System.out.println("Deleted user with ID: " + id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            System.out.println("Error deleting user " + id + ": " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/GetUserById/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        try {
            User user = userServisesImplementation.GetUserById(id);
            if (user == null) {
                System.out.println("User not found with ID: " + id);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
            }
            System.out.println("Returning user by ID: " + user);
            return ResponseEntity.ok(user);
        } catch (Exception e) {
            System.out.println("Error fetching user " + id + ": " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error fetching user: " + e.getMessage());
        }
    }

    @PutMapping("/UpdateUser/{id}")
    public ResponseEntity<?> updateUser(@RequestBody User updatedUser, @PathVariable Long id) {
        try {
            updatedUser.setId(id);
            User result = userServisesImplementation.updateUser(updatedUser);
            System.out.println("Updated user: " + result);
            return ResponseEntity.ok(result);
        } catch (RuntimeException e) {
            System.out.println("Error updating user " + id + ": " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating user: " + e.getMessage());
        }
    }

    @PostMapping("/uploadUserImage/{userId}")
    public ResponseEntity<String> uploadUserImage(@PathVariable Long userId, @RequestParam MultipartFile file) {
        try {
            String result = userServisesImplementation.UplodeUserImage(userId, file);
            System.out.println("Uploaded image for user " + userId + ": " + result);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            System.out.println("Error uploading image for user " + userId + ": " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error uploading image: " + e.getMessage());
        }
    }

    @DeleteMapping("/DeleteImageFromUser/{userId}")
    public ResponseEntity<String> deleteImageFromUser(@PathVariable Long userId) {
        try {
            String result = userServisesImplementation.deleteImageUploades(userId);
            System.out.println("Deleted image for user " + userId + ": " + result);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            System.out.println("Error deleting image for user " + userId + ": " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error deleting image: " + e.getMessage());
        }
    }

    @PostMapping("/updateImageFromUser/{userId}")
    public ResponseEntity<String> updateUserImage(@PathVariable Long userId, @RequestParam("newFile") MultipartFile newFile) {
        try {
            String response = userServisesImplementation.updateImage(userId, newFile);
            System.out.println("Updated image for user " + userId + ": " + response);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            System.out.println("Error updating image for user " + userId + ": " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating image: " + e.getMessage());
        }
    }

}
