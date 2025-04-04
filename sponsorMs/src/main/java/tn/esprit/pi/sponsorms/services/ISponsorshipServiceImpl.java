package tn.esprit.pi.sponsorms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.pi.sponsorms.entities.Notification;
import tn.esprit.pi.sponsorms.entities.SponsorshipDeal;
import tn.esprit.pi.sponsorms.mappers.SponsorshipDealMapper;
import tn.esprit.pi.sponsorms.repositories.SponsorshipDealRepository;
import tn.starter.shared.common.dto.EventDTO;
import tn.starter.shared.common.dto.SponsorshipDealDTO;
import tn.starter.shared.common.utils.KeycloakUtils;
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
		String sponsorFirstName =keycloakUtils.getCurrentUserFirstName();
		String sponsorLastName =keycloakUtils.getCurrentUserLastName();

		sponsorshipDeal.setSponsorId(sponsorId);
		sponsorshipDeal.setOrganizerId(event.organizerId());

		SponsorshipDeal savedDeal = sponsorshipDealRepository.save(sponsorshipDeal);

		//email subject
		String sponsorSubject = "Sponsorship Deal Confirmed";
		//email body
		String sponsorText = "<h2>Thank you ,"  + sponsorFirstName + " " + sponsorLastName + "!</h2>" +
				"<p>Your sponsorship deal has been confirmed.</p>" +
				"<p><strong>Details:</strong> " + savedDeal.getContractDetails() + "</p>" +
				"<p>Best Regards,<br/>The Street League Team</p>";

		// 🔹 Send Confirmation Email to Sponsor
			emailService.sendEmail(sponsorEmail, sponsorSubject, sponsorText);

		//email send to
		String organizerEmail = event.organizerEmail();
		//email subject
		String organizerSubject = "New Event Sponsorship Deal";
		//event name
		String eventTitle = event.title();
		//organizer name
		String organizerFirstName = event.organizerName();
		//email body
		String organizerText = "<h2>Dear "+ organizerFirstName + " ,</h2>" +
				"<p><strong>" + sponsorFirstName + " " + sponsorLastName + "</strong> has agreed to sponsor your event: <strong>" + eventTitle + "</strong>.</p>" +
				"<p>Best regards,</p>" +
				"<p><strong>Event Sponsorship Team</strong></p>";

		// 🔹 Send Email to Event Organizer
			emailService.sendEmail(organizerEmail, organizerSubject, organizerText);

		// Notify organizer when deal is added
			String organizerId = savedDeal.getOrganizerId();
			Notification notification =Notification.builder()
					.receiverUserId(organizerId)
					.senderUserId(sponsorId)
					.message((new StringBuilder("You have a new sponsorship deal for your event ").append(event.title()).append(" check your email for more details ")).toString())
					.read(false)
					.build();
		notificationService.sendNotification(organizerId, notification);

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
