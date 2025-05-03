package tn.esprit.pi.sponsorms.services;

import tn.starter.shared.common.dto.SponsorshipDealDTO;
import tn.starter.shared.mongo.services.IGenericService;
import java.util.List;

public interface ISponsorshipDealInterface extends IGenericService<SponsorshipDealDTO,String> {
	List<SponsorshipDealDTO> getDealsBySponsor(String sponsorId);
	SponsorshipDealDTO cancelDeal(String dealId);
	List<SponsorshipDealDTO> getDealsByEvent(String eventId);
	List<SponsorshipDealDTO> getPassedDealsBySponsor(String sponsorId);
	void pendingToExpiredDeals();
	void confirmedToStartedDeals();
	void startedToEndedDeals();
}