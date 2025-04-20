package tn.esprit.pi.sponsorms.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tn.esprit.pi.sponsorms.entities.Event;
import tn.esprit.pi.sponsorms.entities.SponsorshipDeal;
import tn.esprit.pi.sponsorms.exceptions.SponsorshipNotFoundException;
import tn.esprit.pi.sponsorms.mappers.EventMapper;
import tn.esprit.pi.sponsorms.repositories.EventRepository;
import tn.esprit.pi.sponsorms.repositories.SponsorshipDealRepository;
import tn.starter.shared.common.dto.EventDTO;
import tn.starter.shared.common.enums.SponsorsheapDealStatus;
import tn.starter.shared.common.utils.KeycloakUtils;
import tn.starter.shared.mongo.services.IGenericServiceImpl;

@Slf4j
@Service
@RequiredArgsConstructor
public class IEventServiceImpl extends IGenericServiceImpl<EventDTO, Event,String> implements IEventInterface {

	private final EventRepository eventRepository;
	private final EventMapper eventMapper;
	private final KeycloakUtils keycloakUtils;
	private final SponsorshipDealRepository sponsorshipDealRepository;


	@Override
	public String confirmDeal(String dealId) {
		SponsorshipDeal deal =sponsorshipDealRepository.findById(dealId).orElseThrow(() -> new SponsorshipNotFoundException("Sponsorship deal not found with ID: " + dealId));
		Event event =eventRepository.findById(deal.getEventId()).orElseThrow(() -> new IllegalArgumentException("Event not found"));

		deal.setStatus(SponsorsheapDealStatus.CONFIRMED);
		sponsorshipDealRepository.save(deal);

		event.setSponsorship(true);
		eventRepository.save(event);

		return "✅ Deal " + dealId + " confirmed!";
	}

	@Override
	public String rejectDeal(String dealId) {
		SponsorshipDeal deal =sponsorshipDealRepository.findById(dealId).orElseThrow(() -> new SponsorshipNotFoundException("Sponsorship deal not found with ID: " + dealId));

		deal.setStatus(SponsorsheapDealStatus.REJECTED);
		sponsorshipDealRepository.save(deal);

		return "❌ Deal " + dealId + " rejected!";
	}
}