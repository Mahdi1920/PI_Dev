package tn.esprit.pi.equipems.services;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import tn.esprit.pi.equipems.entity.EquipeEntity;
import tn.esprit.pi.equipems.mapper.EquipeMapper;
import tn.esprit.pi.equipems.repository.EquipeRepository;
import tn.esprit.pi.equipems.repository.MembreEquipeRepository;
import tn.starter.shared.common.dto.EquipeDTO;
import tn.starter.shared.common.utils.KeycloakUtils;
import tn.starter.shared.mongo.services.IGenericServiceImpl;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EquipeServiceImpl extends IGenericServiceImpl<EquipeDTO, EquipeEntity, String> implements EquipeService {


    private final EquipeRepository equipeRepository;
    private final MembreEquipeRepository membreEquipeRepository;
    private final EquipeMapper mapper;


    @Override
    public EquipeDTO add(EquipeDTO dto) {
        EquipeEntity equipeEntity = mapper.toEntity(dto);

        var joueurs = equipeEntity.getJoueurs();
        equipeEntity.setJoueurs(null);
        equipeEntity = equipeRepository.save(equipeEntity);

        if (joueurs != null && !joueurs.isEmpty()) {
            for (var joueur : joueurs) {
                joueur.setEquipeId(equipeEntity.getId());
                membreEquipeRepository.save(joueur);
            }
            equipeEntity.setJoueurs(joueurs);
        }

        return mapper.toDto(equipeEntity);
    }


    @Override
    public String getAdminIdByEquipeId(String equipeId) {
        return equipeRepository.findById(equipeId)
                .map(EquipeEntity::getAdminId) // Récupère l'adminId à partir de l'entité
                .orElseThrow(() -> new IllegalArgumentException("Équipe non trouvée avec l'ID : " + equipeId));
    }
    @Override
    public List<String> getTeamIdsByAdminId(String adminId) {
        return equipeRepository.findByAdminId(adminId)
                .stream()
                .map(EquipeEntity::getId)
                .collect(Collectors.toList());
    }

    @Override
    public boolean isAdminOfTeam(String adminUserId, String teamId) {
        String actualAdminId = getAdminIdByEquipeId(teamId);
        return actualAdminId != null && actualAdminId.equals(adminUserId);
    }


}
