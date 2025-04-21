package tn.esprit.pi.forumms.servicesInterfaces;

import tn.esprit.pi.forumms.entities.Commentaire;
import tn.starter.shared.common.dto.CommentaireDTO;
import tn.starter.shared.jpa.services.IGenericService;

import java.util.List;
import java.util.Optional;

public interface commentaireInterface extends IGenericService<CommentaireDTO, Long>
{
     /* Commentaire ajouterCommentaire(Long posteId, Commentaire commentaire);
    Optional<Commentaire> updateComment(Long commentaireId, String newContent);
    boolean deleteComment(Long commentId);
    List<Commentaire> getAllComments(); */
}
