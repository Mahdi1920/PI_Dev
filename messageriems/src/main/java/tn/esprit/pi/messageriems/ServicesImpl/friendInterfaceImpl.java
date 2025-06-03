package tn.esprit.pi.messageriems.ServicesImpl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.pi.messageriems.entities.Friend;
import tn.esprit.pi.messageriems.entities.User;
import tn.esprit.pi.messageriems.repositories.friendRepository;
import tn.esprit.pi.messageriems.repositories.userRepository;
import tn.esprit.pi.messageriems.servicesInterfaces.friendInterface;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class friendInterfaceImpl implements friendInterface {
    private final friendRepository friendRepository;
    private final userRepository userRepository;

    /*public friendInterfaceImpl(friendRepository friendRepository, userRepository userRepository) {
        this.friendRepository = friendRepository;
        this.userRepository = userRepository;
    } */
    public List<User> getFriends(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return friendRepository.findFriendsByUser(user);
    }

    public void addFriend(Long userId, Long friendId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        User friend = userRepository.findById(friendId)
                .orElseThrow(() -> new RuntimeException("Friend not found"));

        if (friendRepository.existsByUserAndFriend(user, friend)) {
            throw new RuntimeException("Already friends");
        }

        Friend userFriend = new Friend();
        userFriend.setUser(user);
        userFriend.setFriend(friend);
        userFriend.setCreatedAt(LocalDateTime.now());
        friendRepository.save(userFriend);

        Friend friendUser = new Friend();
        friendUser.setUser(friend);
        friendUser.setFriend(user);
        friendUser.setCreatedAt(LocalDateTime.now());
        friendRepository.save(friendUser);
    }

    @Transactional
    public void removeFriend(Long userId, Long friendId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        User friend = userRepository.findById(friendId)
                .orElseThrow(() -> new RuntimeException("Friend not found"));

        friendRepository.deleteByUserAndFriend(user, friend);
        friendRepository.deleteByUserAndFriend(friend, user);
    }
}
