package tn.esprit.pi.sponsorms.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import tn.esprit.pi.sponsorms.entities.SponsorshipDeal;
import tn.starter.shared.common.enums.SponsorshipDealStatus;
import tn.starter.shared.mongo.repositories.BaseRepository;

import java.util.List;

public interface SponsorshipDealRepository extends BaseRepository<SponsorshipDeal,String> {
	Page<SponsorshipDeal> findBySponsorId(String sponsorId, Pageable pageable);
	List<SponsorshipDeal> findByEventId(String eventId);
	Page<SponsorshipDeal> findBySponsorIdAndStatusLike(String sponsorId , SponsorshipDealStatus status, Pageable pageable);
	List<SponsorshipDeal> findByStatusLike(SponsorshipDealStatus status);
	//Page<SponsorshipDeal> findByStatusLike(SponsorshipDealStatus status,Pageable pageable);
	List<SponsorshipDeal> findByStatusLikeOrStatusLike(SponsorshipDealStatus status1, SponsorshipDealStatus status2);
	Page<SponsorshipDeal> findByEventIdAndSponsorIdNull(String eventId, Pageable pageable);

}