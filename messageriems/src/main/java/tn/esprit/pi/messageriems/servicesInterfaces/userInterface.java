package tn.esprit.pi.messageriems.servicesInterfaces;

import org.springframework.web.multipart.MultipartFile;
import tn.esprit.pi.messageriems.entities.User;
import java.util.List;

public interface userInterface {
    public List<User> getAllUsers();
    public User GetUserById(Long id) ;
    public User updateUser(User newUser);
    public void  DeteleteUser (Long id );
    public User AddUser (User NewUser);
    public String UplodeUserImage(Long userId, MultipartFile File);
    public String deleteImageUploades(Long userId);
    public String updateImage(Long UserID, MultipartFile newFile);
}