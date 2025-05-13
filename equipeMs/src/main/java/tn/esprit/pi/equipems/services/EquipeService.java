package tn.esprit.pi.equipems.services;

import tn.esprit.pi.equipems.entity.EquipeEntity;
import tn.starter.shared.common.dto.EquipeDTO;
import tn.starter.shared.mongo.services.IGenericService;

import java.util.List;

public interface EquipeService extends IGenericService<EquipeDTO, String> {

    String getAdminIdByEquipeId(String equipeId);  // Déclarer la méthode dans le service

    boolean isAdminOfTeam(String adminUserId, String teamId); // Nouvelle méthode
    List<String> getTeamIdsByAdminId(String adminId);


}
