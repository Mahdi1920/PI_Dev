package tn.esprit.pi.equipems.services;

import tn.starter.shared.common.dto.InvitationDTO;
import tn.starter.shared.common.enums.Status;
import tn.starter.shared.mongo.services.IGenericService;

import java.util.List;

public interface InvitationService extends IGenericService<InvitationDTO, String> {

    InvitationDTO sendInvitation(InvitationDTO dto);

    // Accepter une invitation
    InvitationDTO acceptInvitation(String id);

    // Refuser une invitation
    InvitationDTO declineInvitation(String id);

    // Récupérer les invitations envoyées par un joueur
    List<InvitationDTO> getDemandesEnvoyees(String joueurId);

    // Récupérer les invitations reçues par un administrateur
    List<InvitationDTO> getDemandesRecues(String adminId);

    // Récupérer les invitations d'une équipe
    List<InvitationDTO> getInvitationsForTeam(String adminUserId, String teamId);

}
