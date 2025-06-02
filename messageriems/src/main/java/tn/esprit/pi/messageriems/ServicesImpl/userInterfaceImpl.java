package tn.esprit.pi.messageriems.ServicesImpl;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.netflix.discovery.provider.Serializer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import tn.esprit.pi.messageriems.entities.User;
import tn.esprit.pi.messageriems.repositories.userRepository;
import tn.esprit.pi.messageriems.servicesInterfaces.userInterface;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class userInterfaceImpl implements userInterface {
    private final Cloudinary cloudinary;
    private final userRepository userRepository;


//    @Autowired
//    public userInterfaceImpl(Cloudinary cloudinary,userRepository userRepository) {
//        this.cloudinary = cloudinary;
//        this.userRepository = userRepository;
//    }

    @Override
    public User GetUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public User updateUser(User user1) {
        if (user1 == null || user1.getId() == null) {
            throw new IllegalArgumentException("User or user ID cannot be null.");
        }

        Optional<User> optionalUser = userRepository.findById(user1.getId());
        if (optionalUser.isPresent()) {
            User existingUser = optionalUser.get();

            if (user1.getUsername() != null) existingUser.setUsername(user1.getUsername());
            if (user1.getLastName() != null) existingUser.setLastName(user1.getLastName());
            if (user1.getEmail() != null) existingUser.setEmail(user1.getEmail());


            return userRepository.save(existingUser);
        } else {
            throw new RuntimeException("User not found.");
        }
    }

    @Override
    public void DeteleteUser(Long id) {
        Optional<User> optionalUser = userRepository.findById(id);
        if (optionalUser.isPresent()) {
            userRepository.delete(optionalUser.get());
        } else {
            throw new RuntimeException("User not found.");
        }
    }

    @Override
    public User AddUser(User newUser) {
        // Validate username only
        if (newUser.getUsername() == null || newUser.getUsername().trim().isEmpty()) {
            throw new RuntimeException("Username is required.");
        }

        // Check for existing user by username (and email if provided)
        if (userRepository.findByUsername(newUser.getUsername()).isPresent()) {
            throw new RuntimeException("User with this username already exists.");
        }
        if (newUser.getEmail() != null && !newUser.getEmail().trim().isEmpty() &&
                userRepository.findUserByEmail(newUser.getEmail()).isPresent()) {
            throw new RuntimeException("User with this email already exists.");
        }

        return userRepository.save(newUser);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }



    @Override
    public String UplodeUserImage(Long userId, MultipartFile file) {
        Optional<User> optionalUser = userRepository.findById(userId);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            try {
                Map<?, ?> uploadResult = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());
                String imageUrl = uploadResult.get("url").toString();
                user.setImagePath(imageUrl);
                userRepository.save(user);
                return imageUrl;
            } catch (IOException e) {
                e.printStackTrace();
                throw new RuntimeException("Image upload failed.");
            }
        } else {
            throw new RuntimeException("User not found.");
        }
    }

    @Override
    public String deleteImageUploades(Long userId) {
        Optional<User> optionalUser = userRepository.findById(userId);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            try {
                if (user.getImagePath() != null) {
                    String publicId = user.getImagePath().substring(user.getImagePath().lastIndexOf("/") + 1).split("\\.")[0];
                    cloudinary.uploader().destroy(publicId, ObjectUtils.emptyMap());
                    user.setImagePath(null);
                    userRepository.save(user);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    @Override
    public String updateImage(Long userId, MultipartFile newFile) {
        deleteImageUploades(userId);
        return UplodeUserImage(userId, newFile);
    }
}
