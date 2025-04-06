package tn.esprit.pi.forumms.servicesImpl;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.pi.forumms.entities.Commentaire;
import tn.esprit.pi.forumms.entities.Poste;
import tn.esprit.pi.forumms.servicesInterfaces.commentaireInterface;
import tn.esprit.pi.forumms.repositories.posteRepository;
import tn.esprit.pi.forumms.repositories.commentaireRepository;
import tn.starter.shared.common.dto.CommentaireDTO;
import tn.starter.shared.jpa.services.IGenericService;
import tn.starter.shared.jpa.services.IGenericServiceImpl;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
@Slf4j
public class commentaireInterfaceImpl extends IGenericServiceImpl<CommentaireDTO,Commentaire, Long> implements commentaireInterface {
  /*  @Autowired public commentaireRepository commentaireRepository;
    @Autowired public posteRepository posteRepository;
    @Override
    public Commentaire ajouterCommentaire(Long posteId, Commentaire commentaire) {
        Poste poste = posteRepository.findById(posteId).orElseThrow();
        commentaire.setPoste(poste);
        return commentaireRepository.save(commentaire);
    }

    @Override
    public Optional<Commentaire> updateComment(Long commentaireId, String newContent) {
        return commentaireRepository.findById(commentaireId).map(comment -> {
            comment.setContent(newContent);
            return commentaireRepository.save(comment);
        });
    }

    @Override
    public boolean deleteComment(Long commentaireId) {
        if (commentaireRepository.existsById(commentaireId)) {
            commentaireRepository.deleteById(commentaireId);
            return true;
        }
        return false;
    }

    @Override
    public List<Commentaire> getAllComments() {
        return commentaireRepository.findAll();
    } */
}
