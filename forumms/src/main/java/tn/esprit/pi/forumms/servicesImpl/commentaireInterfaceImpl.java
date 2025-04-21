package tn.esprit.pi.forumms.servicesImpl;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tn.esprit.pi.forumms.entities.Commentaire;
//import tn.esprit.pi.forumms.mappers.PosteMapper;
import tn.starter.shared.common.dto.CommentaireDTO;
import tn.esprit.pi.forumms.servicesInterfaces.commentaireInterface;
import tn.esprit.pi.forumms.repositories.posteRepository;
import tn.esprit.pi.forumms.repositories.commentaireRepository;

import tn.starter.shared.jpa.services.IGenericServiceImpl;
//@AllArgsConstructor
@RequiredArgsConstructor
@Service
public class commentaireInterfaceImpl
        extends IGenericServiceImpl<CommentaireDTO,Commentaire, Long> implements commentaireInterface {
  // private final commentaireRepository commentaireRepository;

   // private final posteRepository posteRepository;
   // PosteMapper posteMappers;
    //CommentaireMappers commentaireMappers;

   /*  public Commentaire ajouterCommentaire(long posteId, Commentaire commentaire) {
        Poste poste = posteRepository.findById(posteId).orElseThrow();
       // Commentaire comment = commentaireMappers.toEntity(commentaire);
        commentaire.setPoste(poste);
        return commentaireRepository.save(commentaire);
    } /*
/*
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
