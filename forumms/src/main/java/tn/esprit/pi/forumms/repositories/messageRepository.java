package tn.esprit.pi.forumms.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.pi.forumms.entities.Message;

public interface messageRepository extends JpaRepository<Message,Long> {
}
