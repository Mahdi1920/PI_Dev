package tn.esprit.pi.equipems.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.pi.equipems.entity.EquipeEntity;
import tn.esprit.pi.equipems.entity.InvitationEntity;
import tn.esprit.pi.equipems.entity.MembreEquipeEntity;
import tn.esprit.pi.equipems.mapper.EquipeMapper;
import tn.esprit.pi.equipems.repository.EquipeRepository;
import tn.esprit.pi.equipems.repository.InvitationRepository;
import tn.esprit.pi.equipems.repository.MembreEquipeRepository;
import tn.starter.shared.common.dto.EquipeDTO;
import tn.starter.shared.common.enums.Position;
import tn.starter.shared.common.enums.Status;
import tn.starter.shared.common.enums.StatutEquipe;
import tn.starter.shared.common.enums.TypeEquipe;
import tn.starter.shared.mongo.services.IGenericServiceImpl;

import java.util.List;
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
        // Conversion DTO -> Entity
        EquipeEntity entity = equipeMapper.toEntity(dto);

        // Sauvegarde initiale de l'équipe (sans membres)
        EquipeEntity savedEntity = equipeRepository.save(entity);

        // Création automatique du membre admin (capitaine)
        MembreEquipeEntity adminMembre = new MembreEquipeEntity();
        adminMembre.setEquipeId(savedEntity.getId());
        adminMembre.setUserId(savedEntity.getAdminId());
        adminMembre.setStatus(Status.ACCEPTED);
        adminMembre.setPosition(getCapitainePositionByEquipeType(savedEntity.getTypeEquipe()));
        membreEquipeRepository.save(adminMembre);

        // Définir nombre max de joueurs selon type d'équipe
        int maxJoueurs = switch (savedEntity.getTypeEquipe()) {
            case FOOTBALL -> 11;
            case HANDBALL -> 7;
            case BASKETBALL -> 5;
            default -> 0;
        };

        // Récupérer les membres confirmés après ajout du membre admin
        List<MembreEquipeEntity> membresConfirmes = membreEquipeRepository.findByEquipeId(savedEntity.getId())
                .stream()
                .filter(MembreEquipeEntity::isConfirmed)
                .collect(Collectors.toList());

        // Mise à jour du statut selon nombre de membres confirmés
        if (membresConfirmes.size() >= maxJoueurs) {
            savedEntity.setStatutEquipe(StatutEquipe.COMPLETE);
        } else {
            savedEntity.setStatutEquipe(StatutEquipe.EN_ATTENTE);
        }

        // Sauvegarde mise à jour de l'équipe
        savedEntity = equipeRepository.save(savedEntity);
        verifierEtMettreAJourStatutEquipe(savedEntity);

        // Retour du DTO mis à jour
        return equipeMapper.toDto(savedEntity);
    }

    private Position getCapitainePositionByEquipeType(TypeEquipe typeEquipe) {
        return switch (typeEquipe) {
            case FOOTBALL -> Position.CAPITAINE;
            case HANDBALL -> Position.CAPITAINE_HANDBALL;
            case BASKETBALL -> Position.CAPITAINE_BASKET;
            default -> throw new IllegalArgumentException("Type d'équipe non pris en charge : " + typeEquipe);
        };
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
        EquipeEntity equipe = equipeRepository.findById(equipeId)
                .orElseThrow(() -> new RuntimeException("Equipe introuvable"));

        TypeEquipe typeEquipe = equipe.getTypeEquipe();
        List<Position> allPositions = Position.forEquipeType(typeEquipe);

        Set<String> validPositionNames = allPositions.stream()
                .map(Position::name)
                .collect(Collectors.toSet());

        Set<String> occupiedNames = membreEquipeRepository.findByEquipeId(equipeId).stream()
                .filter(MembreEquipeEntity::isConfirmed)
                .map(MembreEquipeEntity::getPosition)
                .map(Position::name)
                .filter(validPositionNames::contains)
                .collect(Collectors.toSet());

        // Exclure toutes les positions de capitaine
        occupiedNames.add("CAPITAINE");
        occupiedNames.add("CAPITAINE_HANDBALL");
        occupiedNames.add("CAPITAINE_BASKET");

        Set<String> reservedNames = invitationRepository.findByEquipeIdAndStatus(equipeId, Status.ACCEPTED).stream()
                .map(i -> i.getPosition())
                .map(Position::name)
                .filter(validPositionNames::contains)
                .collect(Collectors.toSet());

        return allPositions.stream()
                .filter(pos -> !occupiedNames.contains(pos.name()) && !reservedNames.contains(pos.name()))
                .collect(Collectors.toList());
    }

    @Override
    public List<MembreEquipeEntity> getMembresConfirmes(String equipeId) {
        return membreEquipeRepository.findByEquipeId(equipeId).stream()
                .filter(MembreEquipeEntity::isConfirmed)
                .collect(Collectors.toList());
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
    public List<EquipeDTO> getEquipesByFilters(String type, String status) {
        List<EquipeEntity> all = equipeRepository.findAll();

        return all.stream()
                .filter(e -> type == null || e.getTypeEquipe().name().equalsIgnoreCase(type))
                .filter(e -> status == null || e.getStatutEquipe().name().equalsIgnoreCase(status))
                .map(equipeMapper::toDto)
                .collect(Collectors.toList());
    }
    @Override
    public List<InvitationEntity> getInvitationsEnAttente(String equipeId) {
        return invitationRepository.findByEquipeIdAndStatus(equipeId, Status.PENDING);
    }

    @Override
    public EquipeDTO getById(String id) {
        EquipeEntity entity = equipeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Équipe non trouvée avec l'ID : " + id));
        return equipeMapper.toDto(entity);
    }


    @Override
    public List<EquipeDTO> getEquipesCompletesByType(TypeEquipe typeEquipe) {
        System.out.println("Recherche équipes pour type : " + typeEquipe);
        List<EquipeEntity> equipesCompletes = equipeRepository.findByTypeEquipeAndStatutEquipe(typeEquipe, StatutEquipe.COMPLETE);
        System.out.println("Nombre d'équipes trouvées : " + equipesCompletes.size());
        return equipesCompletes.stream()
                .map(equipeMapper::toDto)
                .collect(Collectors.toList());
    }


    public void verifierEtMettreAJourStatutEquipe(EquipeEntity equipe) {
        // 1. Déterminer le nombre requis selon le type d'équipe
        int maxJoueurs = switch (equipe.getTypeEquipe()) {
            case FOOTBALL -> 11;
            case HANDBALL -> 7;
            case BASKETBALL -> 5;
            default -> 0;
        };

        // 2. Compter les membres acceptés dans cette équipe
        List<MembreEquipeEntity> membresConfirmes = membreEquipeRepository.findByEquipeIdAndStatus(equipe.getId(), Status.ACCEPTED);
        int nbMembres = membresConfirmes.size();

        // 3. Comparer et mettre à jour le statut
        if (nbMembres == maxJoueurs) {
            equipe.setStatutEquipe(StatutEquipe.COMPLETE);
        } else {
            equipe.setStatutEquipe(StatutEquipe.EN_ATTENTE);
        }

        // 4. Sauvegarder la mise à jour
        equipeRepository.save(equipe);
    }

    public void reevaluerStatutsEquipes() {
        List<EquipeEntity> equipes = equipeRepository.findAll();

        for (EquipeEntity equipe : equipes) {
            int maxJoueurs = switch (equipe.getTypeEquipe()) {
                case FOOTBALL -> 11;
                case HANDBALL -> 7;
                case BASKETBALL -> 5;
                default -> 0;
            };

            long nbConfirmes = membreEquipeRepository.findByEquipeId(equipe.getId()).stream()
                    .filter(MembreEquipeEntity::isConfirmed)
                    .count();

            equipe.setStatutEquipe(nbConfirmes >= maxJoueurs ? StatutEquipe.COMPLETE : StatutEquipe.EN_ATTENTE);
            equipeRepository.save(equipe);
        }
    }

}


