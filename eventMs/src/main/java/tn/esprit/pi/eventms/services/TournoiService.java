package tn.esprit.pi.eventms.services;

import tn.starter.shared.common.dto.EventDTO;
import tn.starter.shared.common.dto.TournoiDTO;
import tn.starter.shared.jpa.services.IGenericService;

public interface TournoiService extends IGenericService<TournoiDTO, Long> {
    public void generateMatchesForTournoi(Long tournoiId);
    public void startTournoi(Long tournoiId);
    public void terminateTournoi(Long tournoiId);
}
