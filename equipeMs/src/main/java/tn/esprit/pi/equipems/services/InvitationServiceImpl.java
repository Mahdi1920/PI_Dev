package tn.esprit.pi.equipems.services;

import tn.esprit.pi.equipems.mapper.InvitationMapper;
import tn.starter.shared.common.dto.InvitationDTO;
import tn.starter.shared.common.enums.Status;
import tn.starter.shared.mongo.services.IGenericServiceImpl;
import tn.starter.shared.common.utils.KeycloakUtils;
import tn.esprit.pi.equipems.repository.InvitationRepository;
import tn.esprit.pi.equipems.entity.InvitationEntity;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InvitationServiceImpl extends IGenericServiceImpl<InvitationDTO, InvitationEntity, String> implements InvitationService {

    private final InvitationRepository invitationRepository;
    private final KeycloakUtils keycloakUtils;
    private final EquipeService equipeService;
    private final InvitationMapper mapper;

    // Méthode utilitaire pour récupérer l'ID de l'utilisateur actuel
    private String getCurrentUserId() {
        return keycloakUtils.getCurrentUserId();
    }

    // Envoi d'une invitation
    @Override
    public InvitationDTO sendInvitation(InvitationDTO dto) {
        // Récupérer l'ID de l'expéditeur
        String senderId = getCurrentUserId();

        // Validation des informations d'entrée
        if (senderId == null || dto.joueurId() == null || dto.equipeId() == null) {
            throw new IllegalArgumentException("Les informations de l'invitation sont incomplètes.");
        }

        // Mapper le DTO à l'entité
        InvitationEntity entity = mapDtoToEntity(dto);
        entity.setStatus(Status.PENDING);  // Définir le statut sur en attente
        entity.setJoueurId(dto.joueurId());

        // Sauvegarder l'invitation dans la base de données
        InvitationEntity savedEntity = invitationRepository.save(entity);
        return mapEntityToDto(savedEntity);  // Retourner le DTO de l'invitation
    }

    // Accepter une invitation
    @Override
    public InvitationDTO acceptInvitation(String id) {
        InvitationEntity entity = getInvitationById(id);

        // Vérifier si l'utilisateur actuel est un administrateur de l'équipe
        String currentUserId = getCurrentUserId();
        if (!isAdminOfTeam(currentUserId, entity.getEquipeId())) {
            throw new IllegalArgumentException("Seul un administrateur peut accepter cette invitation.");
        }

        // Changer le statut en ACCEPTED
        entity.setStatus(Status.ACCEPTED);
        return mapEntityToDto(invitationRepository.save(entity));  // Retourner l'invitation mise à jour
    }

    // Refuser une invitation
    @Override
    public InvitationDTO declineInvitation(String id) {
        InvitationEntity entity = getInvitationById(id);

        // Vérifier si l'utilisateur actuel est un administrateur de l'équipe
        String currentUserId = getCurrentUserId();
        if (!isAdminOfTeam(currentUserId, entity.getEquipeId())) {
            throw new IllegalArgumentException("Seul un administrateur peut refuser cette invitation.");
        }

        // Changer le statut en REJECTED
        entity.setStatus(Status.REJECTED);
        return mapEntityToDto(invitationRepository.save(entity));  // Retourner l'invitation mise à jour
    }

    // Récupérer les invitations envoyées par un joueur
    @Override
    public List<InvitationDTO> getDemandesEnvoyees(String joueurId) {
        List<InvitationEntity> invitations = invitationRepository.findByJoueurId(joueurId);
        return invitations.stream()
                .map(this::mapEntityToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<InvitationDTO> getDemandesRecues(String adminId) {
        List<InvitationEntity> allInvitations = invitationRepository.findAll(); // plus de findByAdminId
        return allInvitations.stream()
                .filter(invitation -> {
                    String equipeId = invitation.getEquipeId();
                    return equipeService.isAdminOfTeam(adminId, equipeId); // méthode que tu as déjà
                })
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    // Récupérer les invitations d'une équipe
    @Override
    public List<InvitationDTO> getInvitationsForTeam(String adminUserId, String teamId) {
        // Vérifier si l'utilisateur est administrateur de l'équipe
        if (!equipeService.isAdminOfTeam(adminUserId, teamId)) {
            throw new IllegalArgumentException("L'utilisateur n'est pas un administrateur de l'équipe.");
        }

        // Récupérer toutes les invitations de l'équipe
        List<InvitationEntity> invitations = invitationRepository.findByEquipeId(teamId);
        return invitations.stream()
                .map(this::mapEntityToDto)
                .collect(Collectors.toList());
    }

    // Vérifier si l'utilisateur est un administrateur de l'équipe
    private boolean isAdminOfTeam(String userId, String teamId) {
        return equipeService.isAdminOfTeam(userId, teamId);
    }

    // Mapper une entité vers un DTO
    protected InvitationDTO mapEntityToDto(InvitationEntity entity) {
        return new InvitationDTO(
                entity.getEquipeId(),
                entity.getJoueurId(),
                entity.getStatus()
        );
    }

    // Mapper un DTO vers une entité
    protected InvitationEntity mapDtoToEntity(InvitationDTO dto) {
        InvitationEntity entity = new InvitationEntity();
        entity.setEquipeId(dto.equipeId());
        entity.setJoueurId(dto.joueurId());
        entity.setStatus(dto.status());
        return entity;
    }

    // Récupérer une invitation par ID
    private InvitationEntity getInvitationById(String id) {
        return invitationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invitation non trouvée"));
    }
}
