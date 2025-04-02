package tn.esprit.pi.sponsorms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.pi.sponsorms.entities.SponsorshipDeal;
import tn.esprit.pi.sponsorms.mappers.SponsorshipDealMapper;
import tn.esprit.pi.sponsorms.repositories.SponsorshipDealRepository;
import tn.starter.shared.common.dto.EventDTO;
import tn.starter.shared.common.dto.SponsorshipDealDTO;
import tn.starter.shared.common.utils.KeycloakUtils;
import tn.starter.shared.mongo.services.IGenericService;
import tn.starter.shared.mongo.services.IGenericServiceImpl;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ISponsorshipServiceImpl implements ISponsorshipDealInterface /*extends IGenericServiceImpl<SponsorshipDealDTO, SponsorshipDeal,String> implements IGenericService<SponsorshipDealDTO, String> */{

	private final SponsorshipDealRepository sponsorshipDealRepository;
	private final SponsorshipDealMapper sponsorshipDealMapper;
	private final KeycloakUtils keycloakUtils;
	private final EmailService emailService;
	private final INotificationInterface notificationService;
	private final IEventInterface eventService;

	public SponsorshipDealDTO createDeal(SponsorshipDealDTO sponsorshipDealDTO) {
		SponsorshipDeal sponsorshipDeal = sponsorshipDealMapper.toEntity(sponsorshipDealDTO);
		EventDTO event = eventService.getEventById(sponsorshipDealDTO.eventId());

		// 🔹 Get Current Sponsor ID & Email from Keycloak
		String sponsorId = keycloakUtils.getCurrentUserId();
		String sponsorEmail = keycloakUtils.getCurrentUserEmail();
		String sponsorName = keycloakUtils.getCurrentUserName();

		sponsorshipDeal.setSponsorId(sponsorId);
		sponsorshipDeal.setOrganizerId(event.organizerId());
		//sponsorshipDeal.setEventId(event.id());

		SponsorshipDeal savedDeal = sponsorshipDealRepository.save(sponsorshipDeal);
		// 🔹 Send Confirmation Email to Sponsor and Organizer
		//emailService.sendSponsorshipConfirmation(sponsorEmail, sponsorName, sponsorshipDealDTO.getContractDetails());
		//emailService.notifyOrganizerOfSponsorship(sponsorshipDeal.getOrganizerEmail(), sponsorName, event.getTitle());

// 🔹 Send Confirmation Email to Sponsor
		emailService.sendEmail(sponsorEmail, "Sponsorship Deal Confirmed",
				"Dear " + sponsorName + ",\n\nYour sponsorship deal has been confirmed!");

		// 🔹 Send Email to Event Organizer
		emailService.sendEmail(event.organizerEmail(), "New Sponsorship Deal",
				"Dear " + event.organizerName() + ",\n\nA sponsor has joined your event: " + event.title());

//		String message = "A new sponsorship deal has been created for your event!";
//		notificationService.sendNotification(savedDeal.getOrganizerId(), message);
		// Notify organizer when deal is added
		String organizerId = savedDeal.getOrganizerId();
		notificationService.sendNotification(organizerId, sponsorName);
		return sponsorshipDealMapper.toDto(savedDeal);
	}

	public List<SponsorshipDealDTO> getDealsBySponsor(String sponsorId) {
 		List<SponsorshipDeal> deals = sponsorshipDealRepository.findBySponsorId(sponsorId);
		return sponsorshipDealMapper.toListDto(deals);
	}

	private String getIdFromDto(SponsorshipDealDTO sponsorshipDealDTO) {
		try {
			var method = sponsorshipDealDTO.getClass().getMethod("id"); // Assuming "id" is the field name
			return (String) method.invoke(sponsorshipDealDTO);
		} catch (Exception e) {
			throw new IllegalArgumentException("Unable to extract ID from DTO", e);
		}
	}
	public SponsorshipDealDTO updateDeal(SponsorshipDealDTO sponsorshipDealDTO) {
		String id = getIdFromDto(sponsorshipDealDTO); // Extract the ID from DTO (method to be implemented)

		SponsorshipDeal existingEntity = sponsorshipDealRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Entity not found with ID: " + id));

		sponsorshipDealMapper.updateEntityFromDto(sponsorshipDealDTO, existingEntity); // Update fields on the existing entity

		return sponsorshipDealMapper.toDto(sponsorshipDealRepository.save(existingEntity));

	}

	public void deleteDeal(String id) {
		sponsorshipDealRepository.deleteById(id);
	}
}
