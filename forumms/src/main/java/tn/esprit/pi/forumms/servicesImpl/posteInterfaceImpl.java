package tn.esprit.pi.forumms.servicesImpl;


import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.pi.forumms.entities.Poste;
import tn.esprit.pi.forumms.servicesInterfaces.posteInterface;
import tn.esprit.pi.forumms.repositories.posteRepository;
import tn.starter.shared.common.dto.PosteDTO;
import tn.starter.shared.jpa.services.IGenericServiceImpl;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
@Slf4j
public class posteInterfaceImpl extends IGenericServiceImpl<PosteDTO,Poste,Long> implements posteInterface {
   /* @Autowired public posteRepository posteRepository;
   @Override
    public List<Poste> getAllPostes() {
        return posteRepository.findAll();
    }

    @Override
    public Poste publierPoste(Poste poste) {
        return posteRepository.save(poste);
    }

    @Override
    public Optional<Poste> updatePoste(Long posteId, Poste updatedPoste) {
        return posteRepository.findById(posteId).map(poste -> {
            poste.setTitle(updatedPoste.getTitle());
            poste.setContent(updatedPoste.getContent());
            return posteRepository.save(poste);
        });
    }

    @Override
    public boolean deletePoste(Long posteId) {
        if (posteRepository.existsById(posteId)) {
            posteRepository.deleteById(posteId);
            return true;
        }
        return false;
    }
*/

}

