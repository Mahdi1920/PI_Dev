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

@AllArgsConstructor
@Service
@Slf4j
public class commentaireInterfaceImpl implements commentaireInterface {
    @Autowired public commentaireRepository commentaireRepository;
    @Autowired public posteRepository posteRepository;
    @Override
    public Commentaire ajouterCommentaire(Long postId, Commentaire commentaire) {
        Poste poste = posteRepository.findById(postId).orElseThrow();
        commentaire.setPoste(poste);
        return commentaireRepository.save(commentaire);
    }
}
