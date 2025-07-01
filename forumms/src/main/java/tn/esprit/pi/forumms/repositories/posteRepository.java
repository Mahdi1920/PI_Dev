package tn.esprit.pi.forumms.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.pi.forumms.entities.Post;


public interface posteRepository extends JpaRepository<Post,Long>  {

}
