package tn.esprit.pi.eventms.repository;

import tn.esprit.pi.eventms.entity.MatchEntity;
import tn.starter.shared.jpa.repositories.BaseRepository;

import java.util.List;

public interface MatchRepository extends BaseRepository<MatchEntity, Long> {
    List<MatchEntity> findByTournoiId(Long tournoiId);
    List<MatchEntity> findByTournoiIdAndScore(Long tournoiId, String score);

}
