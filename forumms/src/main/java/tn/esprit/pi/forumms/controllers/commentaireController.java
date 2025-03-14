package tn.esprit.pi.forumms.controllers;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.pi.forumms.entities.Commentaire;
import tn.esprit.pi.forumms.servicesInterfaces.commentaireInterface;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/commentaires")
public class commentaireController {
     commentaireInterface commentaireService;

    @PostMapping("/{postId}")
    public Commentaire ajouterCommentaire(@PathVariable Long postId, @RequestBody Commentaire commentaire) {
        return commentaireService.ajouterCommentaire(postId, commentaire);
    }
}
