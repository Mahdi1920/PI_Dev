package tn.esprit.pi.equipems.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.pi.equipems.entity.InvitationEntity;
import tn.esprit.pi.equipems.entity.MembreEquipeEntity;
import tn.esprit.pi.equipems.mapper.InvitationMapper;
import tn.esprit.pi.equipems.mapper.MembreEquipeMapper;
import tn.esprit.pi.equipems.repository.MembreEquipeRepository;
import tn.starter.shared.common.dto.MembreEquipeDTO;
import tn.starter.shared.common.enums.Position;
import tn.starter.shared.mongo.services.IGenericServiceImpl;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MembreEquipeImpl extends IGenericServiceImpl<MembreEquipeDTO, MembreEquipeEntity, String> implements MembreEquipe {

    private final MembreEquipeRepository membreEquipeRepository;
    private final InvitationService invitationService; // si tu as ce service pour gérer les invitations
    private final MembreEquipeMapper mapper;

    @Override
    public InvitationEntity sendRequest(String joueurId, String equipeId, Position position) {
        // Implémente la logique pour envoyer une demande d'adhésion
        // Par exemple, créer une invitation via invitationService
        return invitationService.createInvitation(joueurId, equipeId, position);
    }

    @Override
    public void cancelRequest(String invitationId) {
        // Supposons que cancelRequest signifie supprimer une invitation en attente
        InvitationEntity invitation = invitationService.getInvitationById(invitationId);
        if (invitation == null) {
            throw new IllegalArgumentException("Invitation non trouvée");
        }
        invitationService.deleteInvitation(invitationId);
    }

    @Override
    public void leaveEquipe(String joueurId) {
        var membres = membreEquipeRepository.findByUserId(joueurId);
        if (membres.isEmpty()) {
            throw new IllegalStateException("Le joueur n'est membre d'aucune équipe.");
        }

        // Pour chaque membre (lié à une équipe), supprimer les invitations ACCEPTED
        for (var membre : membres) {
            String equipeId = membre.getEquipeId();

            // Suppression des invitations ACCEPTED pour ce joueur et cette équipe
            invitationService.deleteAcceptedInvitation(joueurId, equipeId);
        }

        // Supprimer les membres (sortie des équipes)
        membreEquipeRepository.deleteAll(membres);
    }



    @Override
    public List<MembreEquipeDTO> getMembresByUserId(String userId) {
        return membreEquipeRepository.findByUserId(userId)
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    public List<MembreEquipeDTO> getAllMembres() {
        return membreEquipeRepository.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }
}
