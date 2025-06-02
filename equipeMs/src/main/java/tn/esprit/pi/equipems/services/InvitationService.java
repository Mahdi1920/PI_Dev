package tn.esprit.pi.equipems.services;

import tn.esprit.pi.equipems.entity.InvitationEntity;
import tn.starter.shared.common.dto.InvitationDTO;
import tn.starter.shared.common.enums.Position;
import tn.starter.shared.common.enums.Status;
import tn.starter.shared.mongo.services.IGenericService;

import java.util.List;

public interface InvitationService extends IGenericService<InvitationDTO, String> {

    InvitationDTO acceptInvitation(String invitationId);

    InvitationDTO refuseInvitation(String invitationId);

    List<InvitationDTO> getPendingInvitationsForEquipe(String equipeId);

    List<InvitationDTO> getInvitationsForJoueur(String joueurId);

    InvitationDTO sendInvitation(InvitationDTO dto);
    InvitationEntity getInvitationById(String id);
    List<InvitationDTO> getInvitationsByEquipeId(String equipeId);

    void deleteInvitation(String id);
    InvitationEntity createInvitation(String joueurId, String equipeId, Position position);
    List<InvitationDTO> getDemandesEnvoyees(String joueurId);
    void deleteAcceptedInvitation(String joueurId, String equipeId);
    List<InvitationDTO> getDemandesRecues(String adminId);

    List<InvitationDTO> getInvitationsForTeam(String adminUserId, String teamId);
}
