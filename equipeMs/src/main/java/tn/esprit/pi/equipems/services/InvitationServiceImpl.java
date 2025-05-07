package tn.esprit.pi.equipems.services;

import tn.esprit.pi.equipems.entity.InvitationEntity;
import tn.esprit.pi.equipems.repository.InvitationRepository;
import tn.starter.shared.common.dto.InvitationDTO;
import tn.starter.shared.mongo.services.IGenericServiceImpl;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import tn.starter.shared.common.enums.Status;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InvitationServiceImpl extends IGenericServiceImpl<InvitationDTO, InvitationEntity, String> implements InvitationService {

    private final InvitationRepository invitationRepository;

    // Méthode pour envoyer une invitation
    @Override
    public InvitationDTO sendInvitation(InvitationDTO invitationDTO) {
        InvitationEntity invitationEntity = new InvitationEntity();
        invitationEntity.setSenderId(invitationDTO.senderId());
        invitationEntity.setReceiverId(invitationDTO.receiverId());
        invitationEntity.setTeamId(invitationDTO.teamId());
        invitationEntity.setStatus(Status.PENDING); // Le statut initial est "en attente"

        InvitationEntity savedInvitation = invitationRepository.save(invitationEntity);

        // Retourne directement un DTO, sans conversion explicite
        return new InvitationDTO(
                savedInvitation.getSenderId(),
                savedInvitation.getReceiverId(),
                savedInvitation.getTeamId(),
                savedInvitation.getStatus()
        );
    }

    // Méthode pour obtenir toutes les invitations d'un joueur
    @Override
    public List<InvitationDTO> getInvitationsForReceiver(String receiverId) {
        return invitationRepository.findByReceiverId(receiverId).stream()
                .map(invitation -> new InvitationDTO(
                        invitation.getSenderId(),
                        invitation.getReceiverId(),
                        invitation.getTeamId(),
                        invitation.getStatus()
                ))
                .collect(Collectors.toList());
    }

    // Méthode pour accepter une invitation
    @Override
    public InvitationDTO acceptInvitation(String invitationId) {
        InvitationEntity invitationEntity = invitationRepository.findById(invitationId)
                .orElseThrow(() -> new RuntimeException("Invitation introuvable"));

        invitationEntity.setStatus(Status.ACCEPTED);
        InvitationEntity updatedInvitation = invitationRepository.save(invitationEntity);

        return new InvitationDTO(
                updatedInvitation.getSenderId(),
                updatedInvitation.getReceiverId(),
                updatedInvitation.getTeamId(),
                updatedInvitation.getStatus()
        );
    }

    // Méthode pour refuser une invitation
    @Override
    public InvitationDTO declineInvitation(String invitationId) {
        InvitationEntity invitationEntity = invitationRepository.findById(invitationId)
                .orElseThrow(() -> new RuntimeException("Invitation introuvable"));

        invitationEntity.setStatus(Status.DECLINED);
        InvitationEntity updatedInvitation = invitationRepository.save(invitationEntity);

        return new InvitationDTO(
                updatedInvitation.getSenderId(),
                updatedInvitation.getReceiverId(),
                updatedInvitation.getTeamId(),
                updatedInvitation.getStatus()
        );
    }
}
