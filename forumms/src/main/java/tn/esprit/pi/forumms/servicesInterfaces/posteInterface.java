package tn.esprit.pi.forumms.servicesInterfaces;
import tn.esprit.pi.forumms.entities.Poste;
import tn.starter.shared.common.dto.PosteDTO;
import tn.starter.shared.jpa.services.IGenericService;

import java.util.List;
import java.util.Optional;

public interface posteInterface
        extends IGenericService<PosteDTO, Long>
{
   // List<Poste> getAllPostes();

    //Poste publierPoste(Poste poste) ;

    //Optional<Poste> updatePoste(Long posteId, Poste updatedPoste);
   // boolean deletePoste(Long posteId);
}
