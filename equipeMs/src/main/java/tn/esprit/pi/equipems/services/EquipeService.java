package tn.esprit.pi.equipems.services;

import tn.esprit.pi.equipems.entity.EquipeEntity;
import tn.esprit.pi.equipems.entity.InvitationEntity;
import tn.esprit.pi.equipems.entity.MembreEquipeEntity;
import tn.starter.shared.common.dto.EquipeDTO;
import tn.starter.shared.common.enums.Position;
import tn.starter.shared.common.enums.TypeEquipe;
import tn.starter.shared.mongo.services.IGenericService;

import java.util.List;

public interface EquipeService extends IGenericService<EquipeDTO, String> {

    String getAdminIdByEquipeId(String equipeId);  // Déclarer la méthode dans le service

    boolean isAdminOfTeam(String adminUserId, String teamId); // Nouvelle méthode
    List<String> getTeamIdsByAdminId(String adminId);

    List<Position> getAvailablePositions(String equipeId);

String getNomById(String equipeId);
    List<MembreEquipeEntity> getMembresConfirmes(String equipeId);

    void removeMembre(String equipeId, String joueurId);
    List<EquipeDTO> getEquipesByFilters(String type, String status);
    EquipeDTO getById(String id);

    List<InvitationEntity> getInvitationsEnAttente(String equipeId);
    List<EquipeDTO> getEquipesCompletesByType(TypeEquipe typeEquipe);
    void reevaluerStatutsEquipes();
    void verifierEtMettreAJourStatutEquipe(EquipeEntity equipe);
}
