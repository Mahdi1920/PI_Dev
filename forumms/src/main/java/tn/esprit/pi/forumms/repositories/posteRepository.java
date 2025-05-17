package tn.esprit.pi.forumms.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.pi.forumms.entities.Post;
import tn.starter.shared.jpa.repositories.BaseRepository;

import java.util.Optional;

public interface posteRepository extends JpaRepository<Post,Long>  {

}
