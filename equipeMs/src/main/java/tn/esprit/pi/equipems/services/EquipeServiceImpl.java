package tn.esprit.pi.equipems.services;

import org.springframework.stereotype.Service;
import tn.esprit.pi.equipems.entity.EquipeEntity;
import tn.esprit.pi.equipems.entity.InvitationEntity;
import tn.esprit.pi.equipems.entity.MembreEquipeEntity;
import tn.esprit.pi.equipems.mapper.EquipeMapper;
import tn.esprit.pi.equipems.repository.EquipeRepository;
import tn.esprit.pi.equipems.repository.InvitationRepository;
import tn.esprit.pi.equipems.repository.MembreEquipeRepository;
import tn.starter.shared.common.dto.EquipeDTO;
import tn.starter.shared.common.enums.Status;
import tn.starter.shared.common.enums.TypeEquipe;
import tn.starter.shared.mongo.services.IGenericServiceImpl;
import lombok.RequiredArgsConstructor;
import tn.starter.shared.common.enums.Position;
import tn.starter.shared.common.enums.StatutEquipe;

import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EquipeServiceImpl extends IGenericServiceImpl<EquipeDTO, EquipeEntity, String> implements EquipeService {

    private final EquipeRepository equipeRepository;
    private final MembreEquipeRepository membreEquipeRepository;
    private final InvitationRepository invitationRepository;
    private final EquipeMapper equipeMapper;

    @Override
    public EquipeDTO add(EquipeDTO dto) {
        EquipeEntity entity = equipeMapper.toEntity(dto);

        int maxJoueurs = switch (entity.getTypeEquipe()) {
            case FOOTBALL -> 11;
            case HANDBALL -> 7;
            case BASKET -> 5;
            default -> 0;
        };

        if (entity.getJoueurs() != null && entity.getJoueurs().size() >= maxJoueurs) {
            entity.setStatutEquipe(StatutEquipe.COMPLÈTE);
        } else {
            entity.setStatutEquipe(StatutEquipe.EN_ATTENTE);
        }

        EquipeEntity savedEntity = equipeRepository.save(entity);
        return equipeMapper.toDto(savedEntity);
    }

    @Override
    public String getAdminIdByEquipeId(String equipeId) {
        return equipeRepository.findById(equipeId)
                .map(EquipeEntity::getAdminId)
                .orElseThrow(() -> new IllegalArgumentException("Équipe non trouvée avec l'ID : " + equipeId));
    }

    @Override
    public boolean isAdminOfTeam(String adminUserId, String teamId) {
        String actualAdminId = getAdminIdByEquipeId(teamId);
        return actualAdminId != null && actualAdminId.equals(adminUserId);
    }

    @Override
    public List<String> getTeamIdsByAdminId(String adminId) {
        return equipeRepository.findByAdminId(adminId)
                .stream()
                .map(EquipeEntity::getId)
                .collect(Collectors.toList());
    }
    public String getNomById(String equipeId) {
        return equipeRepository.findById(equipeId)
                .map(EquipeEntity::getNom)
                .orElse(null);
    }
    @Override
    public List<Position> getAvailablePositions(String equipeId) {
        // Récupérer l'équipe
        EquipeEntity equipe = equipeRepository.findById(equipeId)
                .orElseThrow(() -> new RuntimeException("Equipe introuvable"));

        // Toutes les positions du type d'équipe
        List<Position> allPositions = Position.forEquipeType(equipe.getTypeEquipe());

        // Positions déjà occupées (par name)
        Set<String> occupiedNames = membreEquipeRepository.findByEquipeId(equipeId).stream()
                .filter(MembreEquipeEntity::isConfirmed)
                .map(m -> m.getPosition().name())
                .collect(Collectors.toSet());

        // Forcer exclusion des capitaines (tous types)
        occupiedNames.add("CAPITAINE");
        occupiedNames.add("CAPITAINE_HANDBALL");
        occupiedNames.add("CAPITAINE_BASKET");

        // Positions réservées (par name)
        Set<String> reservedNames = invitationRepository.findByEquipeIdAndStatus(equipeId, Status.ACCEPTED).stream()
                .map(i -> i.getPosition().name())
                .collect(Collectors.toSet());

        System.out.println("Positions occupées (names) : " + occupiedNames);
        System.out.println("Positions réservées (names) : " + reservedNames);

        // Filtrage
        List<Position> availablePositions = allPositions.stream()
                .filter(pos -> !occupiedNames.contains(pos.name()) && !reservedNames.contains(pos.name()))
                .collect(Collectors.toList());

        System.out.println("Positions disponibles après filtrage : " + availablePositions);

        return availablePositions;
    }


    private List<Position> getPositionsByEquipeType(TypeEquipe typeEquipe) {
        return Position.forEquipeType(typeEquipe);
    }

    @Override
    public List<MembreEquipeEntity> getMembresConfirmes(String equipeId) {
        List<MembreEquipeEntity> membresEquipe = membreEquipeRepository.findByEquipeId(equipeId);
        return membresEquipe.stream()
                .filter(MembreEquipeEntity::isConfirmed)
                .collect(Collectors.toList());
    }

    public boolean positionTaken(String equipeId, Position position) {
        return membreEquipeRepository.existsByEquipeIdAndPosition(equipeId, position);
    }

    @Override
    public void removeMembre(String equipeId, String joueurId) {
        List<MembreEquipeEntity> membresEquipe = membreEquipeRepository.findByEquipeId(equipeId);
        MembreEquipeEntity membre = membresEquipe.stream()
                .filter(m -> m.getUserId().equals(joueurId))
                .findFirst()
                .orElse(null);

        if (membre != null) {
            membreEquipeRepository.delete(membre);
        } else {
            throw new RuntimeException("Membre non trouvé dans l'équipe");
        }
    }

    @Override
    public List<InvitationEntity> getInvitationsEnAttente(String equipeId) {
        return invitationRepository.findByEquipeIdAndStatus(equipeId, Status.PENDING);
    }

}
