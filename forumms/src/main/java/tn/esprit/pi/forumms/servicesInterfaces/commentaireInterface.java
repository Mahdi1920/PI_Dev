package tn.esprit.pi.forumms.servicesInterfaces;

import tn.esprit.pi.forumms.entities.Commentaire;

public interface commentaireInterface {
    public Commentaire ajouterCommentaire(Long postId, Commentaire commentaire);
}
