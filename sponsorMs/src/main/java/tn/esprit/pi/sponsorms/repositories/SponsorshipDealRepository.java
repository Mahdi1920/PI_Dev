package tn.esprit.pi.sponsorms.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.Aggregation;
import tn.esprit.pi.sponsorms.entities.SponsorshipDeal;
import tn.esprit.pi.sponsorms.services.GroupedCountProjection;
import tn.esprit.pi.sponsorms.services.GroupedEventCountProjection;
import tn.esprit.pi.sponsorms.services.MonthCountProjection;
import tn.esprit.pi.sponsorms.services.StatusCountProjection;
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

	@Aggregation(pipeline = {
			"{ $group: { _id: '$status', count: { $sum: 1 } } }"
	})
	List<StatusCountProjection> countDealsByStatus();

	@Aggregation(pipeline = {
			"{ $group: { _id: { $dateToString: { format: '%Y-%m', date: '$startDate' } }, count: { $sum: 1 } } }",
			"{ $sort: { '_id': 1 } }"
	})
	List<MonthCountProjection> countDealsByMonth();

	@Aggregation(pipeline = {
			"{ $group: { _id: '$sponsorName', count: { $sum: 1 } } }",
			"{ $sort: { count: -1 } }"
	})
	List<GroupedCountProjection> countDealsBySponsor();

	@Aggregation(pipeline = {
			"{ $group: { _id: '$eventId', count: { $sum: 1 } } }",
			"{ $addFields: { eventObjectId: { $toObjectId: '$_id' } } }",
			"{ $lookup: { from: 'events', localField: 'eventObjectId', foreignField: '_id', as: 'eventInfo' } }",
			"{ $unwind: '$eventInfo' }",
			"{ $project: { title: '$eventInfo.title', count: 1 } }",
			"{ $sort: { count: -1 } }"
	})
	List<GroupedEventCountProjection> countDealsByEvent();

}