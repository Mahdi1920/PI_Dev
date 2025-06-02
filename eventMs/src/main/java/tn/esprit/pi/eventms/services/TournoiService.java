package tn.esprit.pi.eventms.services;

import tn.esprit.pi.eventms.entity.MatchEntity;
import tn.starter.shared.common.dto.EventDTO;
import tn.starter.shared.common.dto.TournoiDTO;
import tn.starter.shared.jpa.services.IGenericService;

import java.util.List;

public interface TournoiService extends IGenericService<TournoiDTO, Long> {
     void generateMatchesForTournoi(Long tournoiId);
    void startTournoi(Long tournoiId);
     void terminateTournoi(Long tournoiId);
    MatchEntity createAmicalMatch(Long tournoiId, String equipe1Id, String equipe2Id);
    List<MatchEntity> avancerTournoi(Long tournoiId);

}
