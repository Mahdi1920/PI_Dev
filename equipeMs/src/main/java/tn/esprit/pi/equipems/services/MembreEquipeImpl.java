package tn.esprit.pi.equipems.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.pi.equipems.entity.JoueurEntity;
import tn.esprit.pi.equipems.entity.MembreEquipeEntity;
import tn.esprit.pi.equipems.mapper.MembreEquipeMapper;
import tn.esprit.pi.equipems.repository.MembreEquipeRepository;
import tn.starter.shared.common.dto.JoueurDTO;
import tn.starter.shared.common.dto.MembreEquipeDTO;
import tn.starter.shared.common.enums.Position;
import tn.starter.shared.common.utils.KeycloakUtils;
import tn.starter.shared.mongo.services.IGenericServiceImpl;



@Service
@RequiredArgsConstructor
public class MembreEquipeImpl extends IGenericServiceImpl<MembreEquipeDTO, MembreEquipeEntity, String> implements MembreEquipe {

    private final MembreEquipeRepository membreEquipeRepository;
    private final MembreEquipeMapper membreEquipeMapper; // Injection du Mapper

    public MembreEquipeDTO rejoindreEquipe(String equipeId, Position position) {
        KeycloakUtils keycloakUtils = new KeycloakUtils();

        MembreEquipeEntity membre = new MembreEquipeEntity();
        membre.setNom(keycloakUtils.getCurrentUserName());
        membre.setUserId(keycloakUtils.getCurrentUserId()); // Assure-toi que ce champ existe dans MembreEquipeEntity
        membre.setPosition(position); // le joueur choisit la position
        membre.setConfirmed(false);
        membre.setEquipeId(equipeId);

        MembreEquipeEntity saved = membreEquipeRepository.save(membre);

        return membreEquipeMapper.toDto(saved);
    }
}


