package tn.esprit.pi.equipems.services;

import tn.starter.shared.common.dto.InvitationDTO;
import tn.starter.shared.mongo.services.IGenericService;

import java.util.List;

public interface InvitationService extends IGenericService<InvitationDTO, String> {

    InvitationDTO sendInvitation(InvitationDTO invitationDTO);

    List<InvitationDTO> getInvitationsForReceiver(String receiverId);

    InvitationDTO acceptInvitation(String invitationId);

    InvitationDTO declineInvitation(String invitationId);
}
