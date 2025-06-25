package tn.esprit.pi.forumms.controllers;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tn.esprit.pi.forumms.entities.Commentaire;
import tn.esprit.pi.forumms.servicesInterfaces.commentaireInterface;
//import tn.starter.shared.common.dto.CommentaireDTO;
import tn.starter.shared.jpa.controllers.GenericController;

import java.util.List;

//@RequiredArgsConstructor
//@AllArgsConstructor
@RestController
@RequestMapping("api/commentaires")
public class commentaireController  {
private final commentaireInterface commentaireInterface;

    public commentaireController(commentaireInterface commentaireInterface) {
        this.commentaireInterface = commentaireInterface;
    }

    // Add a commentaire to a post
    @PostMapping("/post/{postId}")
    public ResponseEntity<Commentaire> addCommentaireToPost(
            @PathVariable Long postId,
            @RequestBody Commentaire commentaire) {
        Commentaire createdCommentaire = commentaireInterface.addCommentaireToPost(postId, commentaire);
        return ResponseEntity.ok(createdCommentaire);
    }

    // Get all commentaires for a post
    @GetMapping("/post/{postId}")
    public ResponseEntity<List<Commentaire>> getCommentairesByPostId(@PathVariable Long postId) {
        List<Commentaire> commentaires = commentaireInterface.getCommentairesByPostId(postId);
        return ResponseEntity.ok(commentaires);
    }

    // Delete a commentaire
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCommentaire(@PathVariable Long id) {
        commentaireInterface.deleteCommentaire(id);
        return ResponseEntity.noContent().build();
    }

    // Update a commentaire
    @PutMapping("/{id}")
    public ResponseEntity<Commentaire> updateCommentaire(
            @PathVariable Long id,
            @RequestBody Commentaire updatedCommentaire) {
        Commentaire commentaire = commentaireInterface.updateCommentaire(id, updatedCommentaire);
        return ResponseEntity.ok(commentaire);
    }

    // Upload an image for a commentaire
    @PostMapping("/{id}/uploadImage")
    public ResponseEntity<String> uploadCommentaireImage(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) {
        String imageUrl = commentaireInterface.uploadCommentaireImage(id, file);
        return ResponseEntity.ok(imageUrl);
    }
    // Delete image from a commentaire
    @DeleteMapping("/{id}/deleteImage")
    public ResponseEntity<String> deleteCommentaireImage(@PathVariable Long id) {
        commentaireInterface.deleteCommentaireImage(id);
        return ResponseEntity.ok("Image deleted successfully!");
    }

    // Update image of a commentaire
    @PutMapping("/{id}/updateImage")
    public ResponseEntity<String> updateCommentaireImage(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile newFile) {
        String imageUrl = commentaireInterface.updateCommentaireImage(id, newFile);
        return ResponseEntity.ok(imageUrl);
    }
}

