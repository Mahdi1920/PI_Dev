package tn.esprit.pi.sponsorms.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.pi.sponsorms.entities.SponsorshipDeal;
import tn.esprit.pi.sponsorms.mappers.SponsorshipDealMapper;
import tn.esprit.pi.sponsorms.repositories.SponsorshipDealRepository;
import tn.starter.shared.common.dto.SponsorshipDealDTO;
import java.time.LocalDate;
import java.util.List;
import tn.starter.shared.common.enums.SponsorsheapDealStatus;
import tn.starter.shared.mongo.services.IGenericServiceImpl;

@Slf4j
@Service
@RequiredArgsConstructor
public class ISponsorshipServiceImpl extends IGenericServiceImpl<SponsorshipDealDTO, SponsorshipDeal,String> implements ISponsorshipDealInterface/* implements IGenericService<SponsorshipDealDTO, String> */ {
	private final SponsorshipDealRepository sponsorshipDealRepository;
	private final SponsorshipDealMapper sponsorshipDealMapper;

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

	@Override
	public List<SponsorshipDealDTO> getPassedDealsBySponsor(String sponsorId) {
		return sponsorshipDealMapper.toListDto(sponsorshipDealRepository.findBySponsorIdAndStatusLikeOrStatusLike(sponsorId,SponsorsheapDealStatus.CONFIRMED,SponsorsheapDealStatus.ENDED));
	}

	@Override
	@Transactional
	@Scheduled(cron = "0 0 0 * * *" )
	public void pendingToExpiredDeals() {
		LocalDate today = LocalDate.now();
		List<SponsorshipDeal> dealsPending =sponsorshipDealRepository.findByStatusLike(SponsorsheapDealStatus.PENDING);
		for(SponsorshipDeal deal : dealsPending) {
			if (deal.getStartDate().toLocalDate().isBefore(today)) {
				deal.setStatus(SponsorsheapDealStatus.EXPIRED);
				sponsorshipDealRepository.save(deal);
			}
		}
	}

	@Override
	//@Transactional
	@Scheduled(cron = "0 0 0 * * *" )
	public void confirmedToStartedDeals() {
		LocalDate today = LocalDate.now();
		List<SponsorshipDeal> dealsPending =sponsorshipDealRepository.findByStatusLike(SponsorsheapDealStatus.CONFIRMED);
		for(SponsorshipDeal deal : dealsPending) {
			if (deal.getStartDate().toLocalDate().isEqual(today)) {
				deal.setStatus(SponsorsheapDealStatus.STARTED);
				sponsorshipDealRepository.save(deal);
			}
		}
	}

	@Override
	//@Transactional
	@Scheduled(cron = "0 0 0 * * *" )
	public void startedToEndedDeals() {
		LocalDate today = LocalDate.now();
		List<SponsorshipDeal> dealsPending =sponsorshipDealRepository.findByStatusLike(SponsorsheapDealStatus.STARTED);
		for(SponsorshipDeal deal : dealsPending) {
			if (deal.getEndDate().toLocalDate().isBefore(today)) {
				deal.setStatus(SponsorsheapDealStatus.ENDED);
				sponsorshipDealRepository.save(deal);
			}
		}
	}
}