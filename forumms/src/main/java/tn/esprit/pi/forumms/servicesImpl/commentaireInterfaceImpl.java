package tn.esprit.pi.forumms.servicesImpl;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import tn.esprit.pi.forumms.entities.Commentaire;
import tn.esprit.pi.forumms.entities.Post;
import tn.starter.shared.common.dto.CommentaireDTO;
import tn.esprit.pi.forumms.servicesInterfaces.commentaireInterface;
import tn.esprit.pi.forumms.repositories.posteRepository;
import tn.esprit.pi.forumms.repositories.commentaireRepository;

import tn.starter.shared.jpa.services.IGenericServiceImpl;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

//@AllArgsConstructor
//@RequiredArgsConstructor
@Service
public class commentaireInterfaceImpl implements commentaireInterface {
  private final commentaireRepository commentaireRepository;
  private final posteRepository postRepository;
    private final Cloudinary cloudinary;

    public commentaireInterfaceImpl(commentaireRepository commentaireRepository,posteRepository postRepository, Cloudinary cloudinary) {
        this.commentaireRepository = commentaireRepository;
        this.postRepository = postRepository;
        this.cloudinary = cloudinary;
    }
    @Override
    public Commentaire addCommentaireToPost(Long postId, Commentaire commentaire) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Poste n'existe pas"));
        commentaire.setPost(post);
        return commentaireRepository.save(commentaire);
    }

    @Override
    public List<Commentaire> getCommentairesByPostId(Long postId) {
        return commentaireRepository.findByPostId(postId);
    }

    @Override
    public void deleteCommentaire(Long id) {
        commentaireRepository.findById(id).ifPresent(commentaire -> {
            try {
                if (commentaire.getImageUrl() != null) {
                    String publicId = commentaire.getImageUrl().substring(commentaire.getImageUrl().lastIndexOf("/") + 1).split("\\.")[0];
                    cloudinary.uploader().destroy(publicId, ObjectUtils.emptyMap());
                }
                commentaireRepository.deleteById(id);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    @Override
    public Commentaire updateCommentaire(Long id, Commentaire updatedCommentaire) {
        Commentaire commentaire = commentaireRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commentaire n'existe pas"));
        commentaire.setContenu(updatedCommentaire.getContenu());
        commentaireRepository.save(commentaire);
        return commentaire;
    }

    public String uploadCommentaireImage(Long commentaireId, MultipartFile file) {
        Optional<Commentaire> optionalCommentaire = commentaireRepository.findById(commentaireId);
        if (optionalCommentaire.isPresent()) {
            Commentaire commentaire = optionalCommentaire.get();
            try {
                Map uploadResult = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());
                commentaire.setImageUrl(uploadResult.get("url").toString());
                commentaireRepository.save(commentaire);
                return commentaire.getImageUrl();
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        } else {
            return "Commentaire n'existe pas";
        }
    }

    public String deleteCommentaireImage(Long commentaireId) {
        commentaireRepository.findById(commentaireId).ifPresent(commentaire -> {
            try {
                if (commentaire.getImageUrl() != null) {
                    String publicId = commentaire.getImageUrl().substring(commentaire.getImageUrl().lastIndexOf("/") + 1).split("\\.")[0];
                    cloudinary.uploader().destroy(publicId, ObjectUtils.emptyMap());
                    commentaire.setImageUrl(null);
                    commentaireRepository.save(commentaire);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        return null;
    }

    public String updateCommentaireImage(Long commentaireId, MultipartFile newFile) {
        deleteCommentaireImage(commentaireId);
        return uploadCommentaireImage(commentaireId, newFile);
    }
}
