package tn.esprit.pi.equipems.services;

import org.springframework.transaction.annotation.Transactional;
import tn.esprit.pi.equipems.entity.EquipeEntity;
import tn.esprit.pi.equipems.entity.MembreEquipeEntity;
import tn.esprit.pi.equipems.mapper.InvitationMapper;
import tn.esprit.pi.equipems.repository.EquipeRepository;
import tn.esprit.pi.equipems.repository.MembreEquipeRepository;
import tn.starter.shared.common.dto.InvitationDTO;
import tn.starter.shared.common.enums.Position;
import tn.starter.shared.common.enums.Status;
import tn.starter.shared.mongo.services.IGenericServiceImpl;
import tn.starter.shared.common.utils.KeycloakUtils;
import tn.esprit.pi.equipems.repository.InvitationRepository;
import tn.esprit.pi.equipems.entity.InvitationEntity;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InvitationServiceImpl extends IGenericServiceImpl<InvitationDTO, InvitationEntity, String> implements InvitationService {

    private final InvitationRepository invitationRepository;
    private final EquipeRepository equipeRepository;

    private final KeycloakUtils keycloakUtils;
    private final EquipeService equipeService;
    private final InvitationMapper mapper;
    private final MembreEquipeRepository membreEquipeRepository;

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

        // NOUVEAU : Vérifier si le joueur est déjà membre d'une autre équipe
        boolean estDejaMembre = !membreEquipeRepository.findByUserId(joueurId).isEmpty();
        if (estDejaMembre) {
            throw new IllegalArgumentException("Vous êtes déjà membre d'une équipe et ne pouvez pas envoyer d'invitations.");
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

        // Vérifier si le joueur est déjà membre d'une autre équipe
        List<MembreEquipeEntity> membresExistants = membreEquipeRepository.findByUserId(entity.getJoueurId());
        if (!membresExistants.isEmpty()) {
            throw new IllegalStateException("Le joueur est déjà membre d'une autre équipe.");
        }

        // 1. Accepter l'invitation actuelle
        entity.setStatus(Status.ACCEPTED);
        invitationRepository.save(entity);

        // 2. Rejeter toutes les autres invitations du joueur
        List<InvitationEntity> autresInvitationsJoueur = invitationRepository.findByJoueurId(entity.getJoueurId());
        for (InvitationEntity autre : autresInvitationsJoueur) {
            if (!autre.getId().equals(entity.getId()) && autre.getStatus() == Status.PENDING) {
                autre.setStatus(Status.REJECTED);
                invitationRepository.save(autre);
            }
        }

        // 3. Rejeter autres invitations pour même position dans même équipe
        List<InvitationEntity> memesPositionDansEquipe = invitationRepository.findByEquipeIdAndPositionAndIdNot(
                entity.getEquipeId(),
                entity.getPosition().name(),
                entity.getId()
        );
        for (InvitationEntity autre : memesPositionDansEquipe) {
            if (autre.getStatus() == Status.PENDING) {
                autre.setStatus(Status.REJECTED);
                invitationRepository.save(autre);
            }
        }

        // 4. Ajouter le membre à l'équipe
        MembreEquipeEntity membre = new MembreEquipeEntity();
        membre.setUserId(entity.getJoueurId());
        membre.setNom(entity.getJoueurNom());
        membre.setEquipeId(entity.getEquipeId());
        membre.setPosition(entity.getPosition());
        membre.setStatus(Status.ACCEPTED);

        membreEquipeRepository.save(membre);

        // 5. Vérifier et mettre à jour le statut de l’équipe
        EquipeEntity equipe = equipeRepository.findById(entity.getEquipeId())
                .orElseThrow(() -> new RuntimeException("Équipe non trouvée"));
        equipeService.verifierEtMettreAJourStatutEquipe(equipe);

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


    public void deleteAcceptedInvitation(String joueurId, String equipeId) {
        InvitationEntity invitation = invitationRepository.findByJoueurIdAndEquipeIdAndStatus(joueurId, equipeId, Status.ACCEPTED);
        if (invitation != null) {
            invitationRepository.delete(invitation);
        }
    }
    @Override
    public List<InvitationDTO> getInvitationsByEquipeId(String equipeId) {
        // Supposons que tu utilises un repository MongoDB / JPA

        List<InvitationEntity> invitations = invitationRepository.findByEquipeId(equipeId);

        return invitations.stream()
                .map(mapper::toDto)
                // Convertir entity en DTO
                .collect(Collectors.toList());
    }
}
