package tn.esprit.pi.forumms.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.pi.forumms.entities.Poste;

public interface posteRepository extends JpaRepository<Poste,Long>  {
}
