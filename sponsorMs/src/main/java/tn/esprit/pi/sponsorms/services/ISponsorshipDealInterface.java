package tn.esprit.pi.sponsorms.services;

import tn.starter.shared.common.dto.SponsorshipDealDTO;
import tn.starter.shared.mongo.services.IGenericService;

import java.util.List;

public interface ISponsorshipDealInterface /*extends IGenericService<SponsorshipDealDTO,String> */{
	SponsorshipDealDTO createDeal(SponsorshipDealDTO sponsorshipDealDTO);
	List<SponsorshipDealDTO> getDealsBySponsor(String sponsorId);
	SponsorshipDealDTO updateDeal(SponsorshipDealDTO sponsorshipDealDTO);
	void deleteDeal(String id);
}
