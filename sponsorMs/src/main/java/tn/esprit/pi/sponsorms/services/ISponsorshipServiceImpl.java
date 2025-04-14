package tn.esprit.pi.sponsorms.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tn.esprit.pi.sponsorms.entities.Event;
import tn.esprit.pi.sponsorms.entities.SponsorshipDeal;
import tn.esprit.pi.sponsorms.mappers.EventMapper;
import tn.esprit.pi.sponsorms.mappers.SponsorshipDealMapper;
import tn.esprit.pi.sponsorms.repositories.EventRepository;
import tn.esprit.pi.sponsorms.repositories.SponsorshipDealRepository;
import tn.starter.shared.common.dto.EventDTO;
import tn.starter.shared.common.dto.SponsorshipDealDTO;
import java.util.List;
import tn.starter.shared.common.enums.SponsorsheapDealStatus;
import tn.starter.shared.mongo.services.IGenericServiceImpl;

@Slf4j
@Service
@RequiredArgsConstructor
public class ISponsorshipServiceImpl extends IGenericServiceImpl<SponsorshipDealDTO, SponsorshipDeal,String> implements ISponsorshipDealInterface/* implements IGenericService<SponsorshipDealDTO, String> */ {
	private final SponsorshipDealRepository sponsorshipDealRepository;
	private final SponsorshipDealMapper sponsorshipDealMapper;
	private final EventRepository eventRepository;
	private final EventMapper eventMapper;

	public List<SponsorshipDealDTO> getDealsBySponsor(String sponsorId) {
		List<SponsorshipDeal> deals = sponsorshipDealRepository.findBySponsorId(sponsorId);
		return sponsorshipDealMapper.toListDto(deals);
	}

	public SponsorshipDealDTO cancelDeal(String dealId) {
		SponsorshipDeal deal = sponsorshipDealRepository.findById(dealId)
				.orElseThrow(() -> new IllegalArgumentException("Deal not found"));

		deal.setStatus(SponsorsheapDealStatus.CANCELLED);
		sponsorshipDealRepository.save(deal);
		log.info("status "+deal.getStatus());
		return sponsorshipDealMapper.toDto(deal);
	}

	@Override
	public List<SponsorshipDealDTO> getDealsByEvent(String eventId) {
		List<SponsorshipDeal> deals = sponsorshipDealRepository.findByEventId(eventId);
		return sponsorshipDealMapper.toListDto(deals);
	}
}