package tn.esprit.pi.sponsorms.repositories;

import tn.esprit.pi.sponsorms.entities.SponsorshipDeal;
import tn.starter.shared.mongo.repositories.BaseRepository;
import java.util.List;

public interface SponsorshipDealRepository extends BaseRepository<SponsorshipDeal,String> {
	List<SponsorshipDeal> findBySponsorId(String sponsorId);
	List<SponsorshipDeal> findByEventId(String eventId);
}