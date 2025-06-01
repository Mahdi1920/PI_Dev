package tn.esprit.pi.sponsorms.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import tn.starter.shared.common.dto.SponsorshipDealDTO;
import tn.starter.shared.mongo.services.IGenericService;
import java.util.List;

public interface ISponsorshipDealInterface extends IGenericService<SponsorshipDealDTO,String> {
	SponsorshipDealDTO cancelDeal(String dealId);
	SponsorshipDealDTO confirmDeal(String dealId);
	SponsorshipDealDTO rejectDeal(String dealId);
	List<SponsorshipDealDTO> getDealsByEvent(String eventId);
	Page<SponsorshipDealDTO> getPassedDealsBySponsor(String sponsorId,Pageable pageable);
	Page<SponsorshipDealDTO> getDealsBySponsor(String sponsorId, Pageable pageable);
	void pendingToExpiredDeals();
	void createdToExpiredDeals();
	void confirmedToStartedDeals();
	void startedToEndedDeals();
	List<SponsorshipDealDTO> getConfirmedStartedDeals();
	SponsorshipDealDTO sponsorshipEventWithDiscount(String sponsorshipId);
	Page<SponsorshipDealDTO> getDealsWithoutSponsor(String eventId,Pageable pageable);
	SponsorshipDealDTO discountDealByPackage(SponsorshipDealDTO deal);
}