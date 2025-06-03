package tn.esprit.pi.forumms.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.pi.forumms.entities.Commentaire;
import tn.starter.shared.jpa.repositories.BaseRepository;

import java.util.List;

public interface commentaireRepository extends JpaRepository<Commentaire,Long> {
    List<Commentaire> findByPostId(Long postId);
    void deleteByPostId(Long postId);
}
