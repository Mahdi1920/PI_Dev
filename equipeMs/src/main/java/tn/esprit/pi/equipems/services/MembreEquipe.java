package tn.esprit.pi.equipems.services;

import tn.esprit.pi.equipems.entity.InvitationEntity;
import tn.esprit.pi.equipems.entity.MembreEquipeEntity;
import tn.starter.shared.common.dto.JoueurDTO;
import tn.starter.shared.common.dto.MembreEquipeDTO;
import tn.starter.shared.common.enums.Position;
import tn.starter.shared.mongo.services.IGenericService;

import java.util.List;

public interface MembreEquipe extends IGenericService<MembreEquipeDTO, String> {
    InvitationEntity sendRequest(String joueurId, String equipeId, Position position);

    void cancelRequest(String invitationId);
    void leaveEquipe(String joueurId);
    List<MembreEquipeDTO> getMembresByUserId(String userId);

}