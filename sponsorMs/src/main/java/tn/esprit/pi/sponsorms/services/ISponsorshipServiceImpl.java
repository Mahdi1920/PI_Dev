package tn.esprit.pi.sponsorms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.pi.sponsorms.entities.SponsorshipDeal;
import tn.esprit.pi.sponsorms.mappers.SponsorshipDealMapper;
import tn.esprit.pi.sponsorms.repositories.SponsorshipDealRepository;
import tn.starter.shared.common.dto.SponsorshipDealDTO;
import java.util.List;
import tn.starter.shared.mongo.services.IGenericServiceImpl;

@Service
@RequiredArgsConstructor
public class ISponsorshipServiceImpl extends IGenericServiceImpl<SponsorshipDealDTO, SponsorshipDeal,String> implements ISponsorshipDealInterface/* implements IGenericService<SponsorshipDealDTO, String> */{

	private final SponsorshipDealRepository sponsorshipDealRepository;
	private final SponsorshipDealMapper sponsorshipDealMapper;


	public List<SponsorshipDealDTO> getDealsBySponsor(String sponsorId) {
 		List<SponsorshipDeal> deals = sponsorshipDealRepository.findBySponsorId(sponsorId);
		return sponsorshipDealMapper.toListDto(deals);
	}





}
