package tn.esprit.pi.forumms.servicesInterfaces;

import org.springframework.web.multipart.MultipartFile;
import tn.esprit.pi.forumms.entities.Commentaire;
import tn.starter.shared.common.dto.CommentaireDTO;
import tn.starter.shared.jpa.services.IGenericService;

import java.util.List;
import java.util.Optional;

public interface commentaireInterface {
    Commentaire addCommentaireToPost(Long postId, Commentaire commentaire);
    List<Commentaire> getCommentairesByPostId(Long postId);
    void deleteCommentaire(Long id);
    Commentaire updateCommentaire(Long id, Commentaire commentaire);
    String uploadCommentaireImage(Long commentaireId, MultipartFile file);
    String deleteCommentaireImage(Long commentaireId);
    String updateCommentaireImage(Long commentaireId, MultipartFile newFile);
}
