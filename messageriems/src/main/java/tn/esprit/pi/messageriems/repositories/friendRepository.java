package tn.esprit.pi.messageriems.repositories;

import jdk.jfr.Registered;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.pi.messageriems.entities.Friend;
import tn.esprit.pi.messageriems.entities.User;
import java.util.List;
import feign.Param;

@Registered
public interface friendRepository  extends JpaRepository<Friend, Long> {
    List<Friend> findByUser(User user);

    boolean existsByUserAndFriend(User user, User friend);

    @Query("SELECT f.friend FROM Friend f WHERE f.user = :user")
    List<User> findFriendsByUser(@Param("user") User user);

    @Modifying
    @Query("DELETE FROM Friend f WHERE f.user = :user AND f.friend = :friend")
    void deleteByUserAndFriend(@Param("user") User user, @Param("friend") User friend);
}
