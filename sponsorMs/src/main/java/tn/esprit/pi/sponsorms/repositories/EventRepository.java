package tn.esprit.pi.sponsorms.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import tn.esprit.pi.sponsorms.entities.Event;
import tn.esprit.pi.sponsorms.entities.SponsorshipDeal;
import tn.starter.shared.mongo.repositories.BaseRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface EventRepository extends BaseRepository<Event,String> {
	Page<Event> findByStartDateAfter(LocalDateTime startDate,Pageable pageable);
	List<Event> findByStartDateAfterAndSponsorsNotContains(LocalDateTime startDate,String sponsorId);
	List<Event> findByStartDateAfter(LocalDateTime startDate);
	Page<Event> findByStartDateAfterAndSponsorsNotContains(LocalDateTime startDate,String sponsorId,Pageable pageable);
}