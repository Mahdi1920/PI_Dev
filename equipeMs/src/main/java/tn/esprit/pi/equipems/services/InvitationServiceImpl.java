package tn.esprit.pi.equipems.services;

import org.springframework.transaction.annotation.Transactional;
import tn.esprit.pi.equipems.mapper.InvitationMapper;
import tn.starter.shared.common.dto.InvitationDTO;
import tn.starter.shared.common.enums.Position;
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

    private String getCurrentUserId() {

        return keycloakUtils.getCurrentUserId();
    }

    private String getCurrentUserName() {

        return keycloakUtils.getCurrentUserName();
    }


    @Override
    public InvitationDTO sendInvitation(InvitationDTO dto) {
        String joueurId = getCurrentUserId();
        String joueurNom = getCurrentUserName();
        String equipeNom = equipeService.getNomById(dto.equipeId());

        if (joueurId == null || dto.equipeId() == null || dto.position() == null) {
            throw new IllegalArgumentException("Les informations de l'invitation sont incomplètes.");
        }

        // 1. Vérifier si invitation ACCEPTED existe pour ce joueur et cette équipe
        boolean invitationAcceptedExists = invitationRepository.findByJoueurId(joueurId).stream()
                .anyMatch(inv -> inv.getEquipeId().equals(dto.equipeId()) && inv.getStatus() == Status.ACCEPTED);

        if (invitationAcceptedExists) {
            throw new IllegalArgumentException("Vous avez déjà accepté une invitation pour cette équipe, vous ne pouvez pas en recevoir une autre.");
        }

        // 2. Chercher invitation PENDING existante
        InvitationEntity invitationPending = invitationRepository.findByJoueurId(joueurId).stream()
                .filter(inv -> inv.getEquipeId().equals(dto.equipeId()) && inv.getStatus() == Status.PENDING)
                .findFirst()
                .orElse(null);

        if (invitationPending != null) {
            // Mise à jour de la position sur invitation existante
            invitationPending.setPosition(dto.position());
            InvitationEntity updatedEntity = invitationRepository.save(invitationPending);
            return mapper.toDto(updatedEntity);
        }

        // 3. Sinon, créer une nouvelle invitation PENDING
        InvitationEntity entity = mapper.toEntity(dto);
        entity.setJoueurId(joueurId);
        entity.setStatus(Status.PENDING);
        entity.setJoueurNom(joueurNom);
        entity.setEquipeNom(equipeNom);
        InvitationEntity savedEntity = invitationRepository.save(entity);

        InvitationDTO baseDto = mapper.toDto(savedEntity);
        InvitationDTO fullDto = new InvitationDTO(
                baseDto.id(),
                baseDto.equipeId(),
                baseDto.joueurId(),
                baseDto.status(),
                baseDto.position(),
                joueurNom,
                equipeNom
        );

        return fullDto;
    }

    @Override
    @Transactional
    public InvitationDTO acceptInvitation(String id) {
        InvitationEntity entity = getInvitationById(id);
        String currentUserId = getCurrentUserId();

        if (!isAdminOfTeam(currentUserId, entity.getEquipeId())) {
            throw new IllegalArgumentException("Seul un administrateur peut accepter cette invitation.");
        }

        // 1. Accepter l'invitation actuelle
        entity.setStatus(Status.ACCEPTED);
        invitationRepository.save(entity);

        // 2. Rejeter toutes les autres invitations du joueur (dans d'autres équipes ou mêmes)
        List<InvitationEntity> autresInvitationsJoueur = invitationRepository.findByJoueurId(entity.getJoueurId());
        for (InvitationEntity autre : autresInvitationsJoueur) {
            if (!autre.getId().equals(entity.getId()) && autre.getStatus() == Status.PENDING) {
                autre.setStatus(Status.REJECTED);
                invitationRepository.save(autre);
            }
        }

        // 3. Rejeter les autres invitations pour la même position dans la même équipe
        List<InvitationEntity> memesPositionDansEquipe = invitationRepository.findByEquipeIdAndPositionAndIdNot(
                entity.getEquipeId(),
                entity.getPosition().name(), // ← Position → String
                entity.getId()
        );

        for (InvitationEntity autre : memesPositionDansEquipe) {
            if (autre.getStatus() == Status.PENDING) {
                autre.setStatus(Status.REJECTED);
                invitationRepository.save(autre);
            }
        }

        return mapper.toDto(entity);
    }



    @Override
    public InvitationDTO refuseInvitation(String id) {
        InvitationEntity entity = getInvitationById(id);
        String currentUserId = getCurrentUserId();

        if (!isAdminOfTeam(currentUserId, entity.getEquipeId())) {
            throw new IllegalArgumentException("Seul un administrateur peut refuser cette invitation.");
        }

        entity.setStatus(Status.REJECTED);
        return mapper.toDto(invitationRepository.save(entity));
    }

    @Override
    public List<InvitationDTO> getDemandesEnvoyees(String joueurId) {
        List<InvitationEntity> invitations = invitationRepository.findByJoueurId(joueurId);
        return invitations.stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<InvitationDTO> getDemandesRecues(String adminId) {
        List<String> equipesAdminIds = equipeService.getTeamIdsByAdminId(adminId);
        List<InvitationEntity> invitations = invitationRepository.findByEquipeIdIn(equipesAdminIds);
        return invitations.stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<InvitationDTO> getInvitationsForTeam(String adminUserId, String teamId) {
        if (!equipeService.isAdminOfTeam(adminUserId, teamId)) {
            throw new IllegalArgumentException("L'utilisateur n'est pas un administrateur de l'équipe.");
        }

        List<InvitationEntity> invitations = invitationRepository.findByEquipeId(teamId);
        return invitations.stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<InvitationDTO> getPendingInvitationsForEquipe(String equipeId) {
        List<InvitationEntity> invitations = invitationRepository.findByEquipeIdAndStatus(equipeId, Status.PENDING);
        return invitations.stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<InvitationDTO> getInvitationsForJoueur(String joueurId) {
        List<InvitationEntity> invitations = invitationRepository.findByJoueurId(joueurId);
        return invitations.stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    private boolean isAdminOfTeam(String userId, String teamId) {
        return equipeService.isAdminOfTeam(userId, teamId);
    }


    @Override
    public InvitationEntity createInvitation(String joueurId, String equipeId, Position position) {
        if (joueurId == null || equipeId == null || position == null) {
            throw new IllegalArgumentException("Informations incomplètes pour créer une invitation");
        }

        InvitationEntity invitation = new InvitationEntity();
        invitation.setJoueurId(joueurId);
        invitation.setEquipeId(equipeId);
        invitation.setStatus(Status.PENDING);
        invitation.setPosition(position);

        return invitationRepository.save(invitation);
    }


    @Override
    public InvitationEntity getInvitationById(String id) {
        return invitationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invitation non trouvée"));
    }

    @Override
    public void deleteInvitation(String id) {
        InvitationEntity invitation = getInvitationById(id);
        invitationRepository.delete(invitation);
    }
}
