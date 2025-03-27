package tn.esprit.pi.sponsorms.repositories;

import tn.esprit.pi.sponsorms.entities.EventSponsorship;
import tn.starter.shared.mongo.repositories.BaseRepository;
import java.util.List;

public interface EventSponsorshipRepository extends BaseRepository<EventSponsorship,String> {
	List<EventSponsorship> findByEventId(String eventId);
}
