package tn.esprit.pi.forumms.servicesImpl;


import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.pi.forumms.entities.Poste;
import tn.esprit.pi.forumms.servicesInterfaces.posteInterface;
import tn.esprit.pi.forumms.repositories.posteRepository;
import java.util.List;

@AllArgsConstructor
@Service
@Slf4j
public class posteInterfaceImpl implements posteInterface {
    @Autowired public posteRepository posteRepository;
    @Override
    public List<Poste> getAllPostes() {
        return posteRepository.findAll();
    }

    @Override
    public Poste publierPoste(Poste poste) {
        return posteRepository.save(poste);
    }


    }

