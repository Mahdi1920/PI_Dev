package tn.esprit.pi.sponsorms.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import tn.esprit.pi.sponsorms.entities.SponsorshipDeal;
import tn.starter.shared.common.enums.SponsorsheapDealStatus;
import tn.starter.shared.mongo.repositories.BaseRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface SponsorshipDealRepository extends BaseRepository<SponsorshipDeal,String> {
	Page<SponsorshipDeal> findBySponsorId(String sponsorId, Pageable pageable);
	List<SponsorshipDeal> findByEventId(String eventId);
	Page<SponsorshipDeal> findBySponsorIdAndStatusLike(String sponsorId ,SponsorsheapDealStatus status,Pageable pageable);
	List<SponsorshipDeal> findByStatusLike(SponsorsheapDealStatus status);
	//Page<SponsorshipDeal> findByStatusLike(SponsorsheapDealStatus status,Pageable pageable);
	List<SponsorshipDeal> findByStatusLikeOrStatusLike(SponsorsheapDealStatus status1,SponsorsheapDealStatus status2);
	Page<SponsorshipDeal> findByEventIdAndSponsorIdNull(String eventId, Pageable pageable);

}