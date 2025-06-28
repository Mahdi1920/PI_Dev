package tn.esprit.pi.eventms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.pi.eventms.FeignClient.EquipeClient;
import tn.esprit.pi.eventms.entity.EventEntity;
import tn.esprit.pi.eventms.entity.MatchEntity;
import tn.esprit.pi.eventms.entity.TournoiEntity;
import tn.esprit.pi.eventms.repository.MatchRepository;
import tn.esprit.pi.eventms.repository.TournoiRepository;
import tn.starter.shared.common.dto.EquipeDTO;
import tn.starter.shared.common.dto.EventDTO;
import tn.starter.shared.common.dto.MatchDTO;
import tn.starter.shared.common.enums.TypeTournoi;
import tn.starter.shared.jpa.services.IGenericServiceImpl;

import java.time.LocalDateTime;
import java.util.List;


@Service
@RequiredArgsConstructor
public class MatchServiceImp extends IGenericServiceImpl<MatchDTO, MatchEntity, Long> implements MatchService {

    private final TournoiRepository tournoiRepository;
    private final EquipeClient equipeClient;
    private final MatchRepository matchRepository;
    public MatchEntity createMatchAmical(String label, EquipeDTO equipeA, EquipeDTO equipeB, LocalDateTime dateMatch, Long tournoiId) {
        TournoiEntity tournoi = tournoiRepository.findById(tournoiId)
                .orElseThrow(() -> new RuntimeException("Tournoi introuvable"));

        if (tournoi.getTypeTournoi() != TypeTournoi.AMICAL) {
            throw new IllegalArgumentException("Le tournoi doit être de type AMICAL pour créer un match amical.");
        }

        if (dateMatch.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("La date du match doit être dans le futur");
        }

        EquipeDTO eqA = equipeClient.getEquipeById(equipeA.id());
        EquipeDTO eqB = equipeClient.getEquipeById(equipeB.id());

        if (eqA == null || eqB == null) {
            throw new IllegalArgumentException("Une ou plusieurs équipes sont introuvables");
        }

        MatchEntity match = new MatchEntity();
        match.setLabel(label);
        match.setEquipeAId(eqA.id());
        match.setEquipeBId(eqB.id());
        match.setDateMatch(dateMatch);
        match.setTournoi(tournoi);
        match.setScore(null); // Score à saisir plus tard

        return matchRepository.save(match);
    }


    public List<MatchEntity> getMatchsByTournoiId(Long tournoiId) {
        return matchRepository.findByTournoiId(tournoiId);
    }


}
