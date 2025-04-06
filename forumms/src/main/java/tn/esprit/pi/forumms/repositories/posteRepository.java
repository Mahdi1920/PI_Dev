package tn.esprit.pi.forumms.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.pi.forumms.entities.Poste;
import tn.starter.shared.jpa.repositories.BaseRepository;

public interface posteRepository extends BaseRepository<Poste,Long>  {
}
