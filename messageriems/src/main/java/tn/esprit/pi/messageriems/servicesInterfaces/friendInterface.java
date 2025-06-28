package tn.esprit.pi.messageriems.servicesInterfaces;

import tn.esprit.pi.messageriems.entities.User;

import java.util.List;

public interface friendInterface {

    List<User> getFriends(Long userId);
    void addFriend(Long userId, Long friendId);
    void removeFriend(Long userId, Long friendId);
}
