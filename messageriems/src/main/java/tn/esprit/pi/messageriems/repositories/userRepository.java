package tn.esprit.pi.messageriems.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.pi.messageriems.entities.User;
import java.util.Optional;

public interface userRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findUserByEmail(String email);
    User findUserByEmailAndPassword(String email, String password);

    boolean existsByUsernameOrEmail(String username, String email);

    Optional<User> findByKeycloakId(String keycloakId);
}
