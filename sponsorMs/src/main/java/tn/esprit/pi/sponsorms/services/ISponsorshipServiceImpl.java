package tn.esprit.pi.sponsorms.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tn.esprit.pi.sponsorms.entities.Event;
import tn.esprit.pi.sponsorms.entities.SponsorshipDeal;
import tn.esprit.pi.sponsorms.exceptions.SponsorshipNotFoundException;
import tn.esprit.pi.sponsorms.mappers.SponsorshipDealMapper;
import tn.esprit.pi.sponsorms.repositories.EventRepository;
import tn.esprit.pi.sponsorms.repositories.SponsorshipDealRepository;
import tn.starter.shared.common.dto.DashboardAdminDTO;
import tn.starter.shared.common.dto.SponsorshipDealDTO;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import tn.starter.shared.common.enums.Level;
import tn.starter.shared.common.enums.SponsorshipDealStatus;
import tn.starter.shared.mongo.services.IGenericServiceImpl;

@Slf4j
@Service
@RequiredArgsConstructor
public class ISponsorshipServiceImpl extends IGenericServiceImpl<SponsorshipDealDTO, SponsorshipDeal,String> implements ISponsorshipDealInterface/* implements IGenericService<SponsorshipDealDTO, String> */ {
	private final SponsorshipDealRepository sponsorshipDealRepository;
	private final SponsorshipDealMapper sponsorshipDealMapper;
	private final EventRepository eventRepository;
	private final SimpMessagingTemplate messagingTemplate;

	@Override
	public SponsorshipDealDTO cancelDeal(String dealId) {
		SponsorshipDeal deal = sponsorshipDealRepository.findById(dealId)
				.orElseThrow(() -> new IllegalArgumentException("Deal not found"));
		deal.setStatus(SponsorshipDealStatus.CANCELLED);
		//deal.setSponsorEmail(null);
		//deal.setSponsorName(null);
		//deal.setSponsorId(null);
		sponsorshipDealRepository.save(deal);
		//notifyDealStatusChange(deal);
		return sponsorshipDealMapper.toDto(deal);
	}

	@Override
	public SponsorshipDealDTO confirmDeal(String dealId) {
		SponsorshipDeal deal =sponsorshipDealRepository.findById(dealId).orElseThrow(() -> new SponsorshipNotFoundException("Sponsorship deal not found with ID: " + dealId));
		Event event =eventRepository.findById(deal.getEventId()).orElseThrow(() -> new IllegalArgumentException("Event not found"));
		deal.setStatus(SponsorshipDealStatus.CONFIRMED);
		List<String> sponsors = new ArrayList<>();
		sponsors.add(deal.getSponsorId());
		event.setSponsors(sponsors);
		eventRepository.save(event);
		//notifyDealStatusChange(deal);
		return sponsorshipDealMapper.toDto(sponsorshipDealRepository.save(deal));
	}

	@Override
	public SponsorshipDealDTO rejectDeal(String dealId) {
		SponsorshipDeal deal =sponsorshipDealRepository.findById(dealId).orElseThrow(() -> new SponsorshipNotFoundException("Sponsorship deal not found with ID: " + dealId));
		deal.setStatus(SponsorshipDealStatus.REJECTED);
		sponsorshipDealRepository.save(deal);
		//notifyDealStatusChange(deal);
		return sponsorshipDealMapper.toDto(sponsorshipDealRepository.save(deal));
	}

	@Override
	public List<SponsorshipDealDTO> getDealsByEvent(String eventId) {
		List<SponsorshipDeal> deals = sponsorshipDealRepository.findByEventId(eventId);
		return sponsorshipDealMapper.toListDto(deals);
	}

	@Override
	public Page<SponsorshipDealDTO> getPassedDealsBySponsor(String sponsorId, Pageable pageable) {
		return sponsorshipDealRepository.findBySponsorIdAndStatusLike(sponsorId, SponsorshipDealStatus.ENDED,pageable)
				.map(sponsorshipDealMapper::toDto);
	}

	@Override
	public Page<SponsorshipDealDTO> getDealsBySponsor(String sponsorId, Pageable pageable) {
		return sponsorshipDealRepository.findBySponsorId(sponsorId, pageable)
				.map(sponsorshipDealMapper::toDto);
	}

	@Override
	@Scheduled(cron = "0 0 0 * * *" )
	public void pendingToExpiredDeals() {
		LocalDate today = LocalDate.now();
		List<SponsorshipDeal> dealsPending =sponsorshipDealRepository.findByStatusLike(SponsorshipDealStatus.PENDING);
		for(SponsorshipDeal deal : dealsPending) {
			if (deal.getStartDate().toLocalDate().isBefore(today)) {
				deal.setStatus(SponsorshipDealStatus.EXPIRED);
				sponsorshipDealRepository.save(deal);
				//notifyDealStatusChange(deal);
			}
		}
	}

	@Override
	@Scheduled(cron = "0 0 0 * * *" )
	public void createdToExpiredDeals() {
		LocalDate today = LocalDate.now();
		List<SponsorshipDeal> dealsPending =sponsorshipDealRepository.findByStatusLike(SponsorshipDealStatus.CREATED);
		for(SponsorshipDeal deal : dealsPending) {
			if (deal.getStartDate().toLocalDate().isBefore(today)) {
				deal.setStatus(SponsorshipDealStatus.EXPIRED);
				sponsorshipDealRepository.save(deal);
				//notifyDealStatusChange(deal);
			}
		}
	}

	@Override
	@Scheduled(cron = "0 0 0 * * *" )
	public void confirmedToStartedDeals() {
		LocalDate today = LocalDate.now();
		List<SponsorshipDeal> dealsPending =sponsorshipDealRepository.findByStatusLike(SponsorshipDealStatus.CONFIRMED);
		for(SponsorshipDeal deal : dealsPending) {
			if (deal.getStartDate().toLocalDate().isEqual(today)) {
				deal.setStatus(SponsorshipDealStatus.STARTED);
				sponsorshipDealRepository.save(deal);
				//notifyDealStatusChange(deal);
			}
		}
	}

	@Override
	@Scheduled(cron = "0 0 0 * * *" )
	public void startedToEndedDeals() {
		LocalDate today = LocalDate.now();
		List<SponsorshipDeal> dealsPending =sponsorshipDealRepository.findByStatusLike(SponsorshipDealStatus.STARTED);
		for(SponsorshipDeal deal : dealsPending) {
			if (deal.getEndDate().toLocalDate().isBefore(today)) {
				deal.setStatus(SponsorshipDealStatus.ENDED);
				sponsorshipDealRepository.save(deal);
				//notifyDealStatusChange(deal);
			}
		}
	}

	@Override
	public List<SponsorshipDealDTO> getConfirmedStartedDeals() {
		List<SponsorshipDeal> deals = sponsorshipDealRepository.findByStatusLikeOrStatusLike(SponsorshipDealStatus.CONFIRMED, SponsorshipDealStatus.STARTED);
		return sponsorshipDealMapper.toListDto(deals);
	}

	@Override
	public SponsorshipDealDTO sponsorshipEventWithDiscount(String sponsorshipId) {
		SponsorshipDeal deal = sponsorshipDealRepository.findById(sponsorshipId).orElseThrow(() -> new IllegalArgumentException("Deal not found"));
		deal.setStatus(SponsorshipDealStatus.PENDING);
		return sponsorshipDealMapper.toDto(sponsorshipDealRepository.save(deal));
	}

	@Override
	public Page<SponsorshipDealDTO> getDealsWithoutSponsor(String eventId, Pageable pageable) {
		return sponsorshipDealRepository.findByEventIdAndSponsorIdNull(eventId,pageable)
				.map(sponsorshipDealMapper::toDto);
	}

	@Override
	public SponsorshipDealDTO discountDealByPackage(SponsorshipDealDTO deal) {
		SponsorshipDeal discountDeal = sponsorshipDealMapper.toEntity(deal);
		if(discountDeal.getSponsorshipLevel().equals(Level.BRONZE)){
			discountDeal.setAmount(discountDeal.getAmount()*0.95);
		} else if (discountDeal.getSponsorshipLevel().equals(Level.SILVER)) {
			discountDeal.setAmount(discountDeal.getAmount()*0.9);
		} else if (discountDeal.getSponsorshipLevel().equals(Level.GOLD)) {
			discountDeal.setAmount(discountDeal.getAmount()*0.8);
		} else {
			discountDeal.setAmount(discountDeal.getAmount()*0.7);
		}
		return sponsorshipDealMapper.toDto(sponsorshipDealRepository.save(discountDeal));
	}

//	public void notifyDealStatusChange(SponsorshipDeal deal) {
//		messagingTemplate.convertAndSend("/topic/sponsorship-updates", sponsorshipDealMapper.toDto(deal));
//	}
}