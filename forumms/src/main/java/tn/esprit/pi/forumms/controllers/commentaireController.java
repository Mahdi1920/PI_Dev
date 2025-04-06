package tn.esprit.pi.forumms.controllers;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.forumms.entities.Commentaire;
import tn.esprit.pi.forumms.servicesInterfaces.commentaireInterface;
import org.springframework.http.ResponseEntity;
import tn.starter.shared.common.dto.CommentaireDTO;
import tn.starter.shared.jpa.controllers.GenericController;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@RestController
@RequestMapping("/commentaires")
public class commentaireController extends  GenericController <CommentaireDTO, Long> {
     /* commentaireInterface commentaireService;

    @PostMapping("/{posteId}")
    public Commentaire ajouterCommentaire(@PathVariable Long posteId, @RequestBody Commentaire commentaire) {
        return commentaireService.ajouterCommentaire(posteId, commentaire);
    }

    @PutMapping("/{commentaireId}")
    public ResponseEntity<Commentaire> updateComment(@PathVariable Long commentaireId, @RequestParam String newContent) {
        Optional<Commentaire> updated = commentaireService.updateComment(commentaireId, newContent);
        return updated.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{commentaireId}")
    public ResponseEntity<String> deleteComment(@PathVariable Long commentaireId) {
        return commentaireService.deleteComment(commentaireId) ?
                ResponseEntity.ok("Commentaire supprimé") :
                ResponseEntity.notFound().build();
    }

    @GetMapping("/")
    public List<Commentaire> getAllComments() {
        return commentaireService.getAllComments();
    } */
}
