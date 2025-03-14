package tn.esprit.pi.forumms.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.pi.forumms.entities.Commentaire;

public interface commentaireRepository extends JpaRepository<Commentaire,Long>  {
}
