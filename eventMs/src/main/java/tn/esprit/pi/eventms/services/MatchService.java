package tn.esprit.pi.eventms.services;

import tn.esprit.pi.eventms.entity.MatchEntity;
import tn.starter.shared.common.dto.EquipeDTO;
import tn.starter.shared.common.dto.MatchDTO;
import tn.starter.shared.common.dto.TournoiDTO;
import tn.starter.shared.jpa.services.IGenericService;

import java.time.LocalDateTime;
import java.util.List;

public interface MatchService extends IGenericService<MatchDTO, Long> {

    MatchEntity createMatchAmical(String label, EquipeDTO equipeA, EquipeDTO equipeB, LocalDateTime dateMatch, Long tournoiId);

    List<MatchEntity> getMatchsByTournoiId(Long tournoiId);

}
