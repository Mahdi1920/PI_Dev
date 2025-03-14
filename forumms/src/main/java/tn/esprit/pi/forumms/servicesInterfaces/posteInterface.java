package tn.esprit.pi.forumms.servicesInterfaces;

import tn.esprit.pi.forumms.entities.Poste;

import java.util.List;

public interface posteInterface {
    List<Poste> getAllPostes();

    Poste publierPoste(Poste poste) ;
}
