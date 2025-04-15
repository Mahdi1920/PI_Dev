package tn.esprit.pi.sponsorms.eventListeners;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.mapping.event.AbstractMongoEventListener;
import org.springframework.data.mongodb.core.mapping.event.AfterSaveEvent;
import org.springframework.data.mongodb.core.mapping.event.BeforeConvertEvent;
import org.springframework.stereotype.Component;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import tn.esprit.pi.sponsorms.entities.EventSponsorship;
import tn.esprit.pi.sponsorms.entities.Notification;
import tn.esprit.pi.sponsorms.entities.SponsorshipDeal;
import tn.esprit.pi.sponsorms.mappers.EventMapper;
import tn.esprit.pi.sponsorms.mappers.SponsorshipDealMapper;
import tn.esprit.pi.sponsorms.repositories.EventSponsorshipRepository;
import tn.esprit.pi.sponsorms.repositories.SponsorshipDealRepository;
import tn.esprit.pi.sponsorms.services.EmailService;
import tn.esprit.pi.sponsorms.services.IEventInterface;
import tn.esprit.pi.sponsorms.services.INotificationInterface;
import tn.starter.shared.common.dto.EventDTO;
import tn.starter.shared.common.enums.SponsorsheapDealStatus;
import tn.starter.shared.common.utils.KeycloakUtils;
import java.io.IOException;

@Slf4j
@Component
@RequiredArgsConstructor
public class SponsorshipDealEventListener extends AbstractMongoEventListener<SponsorshipDeal> {
	private final KeycloakUtils keycloakUtils;
	private final EmailService emailService;
	private final INotificationInterface notificationService;
	private final TemplateEngine templateEngine;
	private final IEventInterface eventService;
	private final SponsorshipDealMapper sponsorshipDealMapper;
	private final EventMapper eventMapper;
	private final EventSponsorshipRepository eventSponsorshipRepository;
	private final SponsorshipDealRepository sponsorshipDealRepository;

	public String generateContractHtml(SponsorshipDeal deal, EventDTO event) {
		Context context = new Context();
		context.setVariable("organizerName", event.organizerName());
		context.setVariable("sponsorName", keycloakUtils.getCurrentUserFirstName() + " " + keycloakUtils.getCurrentUserLastName());
		context.setVariable("event", event.title());
		context.setVariable("amount", deal.getAmount());
		context.setVariable("startDate", event.startDate());
		context.setVariable("endDate", event.endDate());
		context.setVariable("description", event.description());
		return templateEngine.process("contract-template", context);
	}

	@Override
	public void onBeforeConvert(BeforeConvertEvent<SponsorshipDeal> event) {
		SponsorshipDeal deal = event.getSource();
//		deal.setStatus(SponsorsheapDealStatus.PENDING);
//		deal.setSponsorId(keycloakUtils.getCurrentUserId());
		// Only set status if it's a new deal
		if (deal.getStatus() == null) {
			deal.setStatus(SponsorsheapDealStatus.PENDING);
		}

		// Only set sponsorId if it's null (i.e., not previously persisted)
		if (deal.getSponsorId() == null) {
			deal.setSponsorId(keycloakUtils.getCurrentUserId());
		}
	}

	@Override
	public void onAfterSave(AfterSaveEvent<SponsorshipDeal> eventListener) {
		String sponsorId = keycloakUtils.getCurrentUserId();
		String sponsorEmail = keycloakUtils.getCurrentUserEmail();
		String sponsorName=keycloakUtils.getCurrentUserFirstName() + " " + keycloakUtils.getCurrentUserLastName();

		SponsorshipDeal deal = eventListener.getSource();
		// ✅ Check if this deal already existed
		boolean dealAlreadyExists = sponsorshipDealRepository.existsById(deal.getId());

		// If the deal exists in DB, then it's an update → skip sending mail
		if (dealAlreadyExists) {
			log.info("SponsorshipDeal already exists → not sending email/notification.");
			return;
		}
		else{

		EventDTO event = eventService.retrieveById(deal.getEventId());
		log.info("event : "+event);
		String filename ="Contract " + event.title() + ".pdf" ;
		String pdfContent = generateContractHtml(deal,event);
		String sponsorSubject = "Sponsorship pre Confirmation";
		String sponsorText = "<h2>Thank you ,"  + sponsorName + "!</h2>" +
				"<p>Your sponsorship deal has been pre confirmed,<br> the event organizer will be confirm the deal.</p>" +
				"<p><strong>Details:</strong> " + deal.getContractDetails() + "</p>" +
				"<p>Best Regards,<br/>Street League Team</p>";
		String organizerId = event.organizerId();
		String organizerEmail = event.organizerEmail();
		String organizerSubject = "New Event Sponsorship Deal";
		String eventTitle = event.title();
		String organizerName = event.organizerName();
		String organizerText = "<h2>Dear "+ organizerName + " ,</h2>" +
				"<p><strong>" + sponsorName + "</strong> has agreed to sponsor your event: <strong>" + eventTitle + "</strong>,<br>Please confirm or reject the deal</p>" +
				"<p>Best regards,</p>" +
				"<p><strong>Street League Team</strong></p>";

		// Automatically associate the event and the deal
		EventSponsorship eventSponsorship = EventSponsorship.builder()
				.eventId(event.id())
				.dealId(deal.getId())
				.build();

		eventSponsorshipRepository.save(eventSponsorship);

		// 🔹 Send Confirmation Email to Sponsor
		try {
			emailService.sendEmail(sponsorEmail,
					sponsorSubject,
					sponsorText,
					"Confirm Deal",
					"http://127.0.0.1:8083/sponsorms/api/v1/event/" + deal.getId() + "confirm",
					filename,
					pdfContent);
		} catch (
				IOException e) {
			throw new RuntimeException(e);
		}

		// 🔹 Send Email to Event Organizer
		try {
			emailService.sendEmail(organizerEmail,
					organizerSubject,
					organizerText,
					null,
					null,
					filename,
					pdfContent);
		} catch (IOException e) {
			throw new RuntimeException(e);
		}

		// Notify organizer when deal is added

		Notification notification =Notification.builder()
				.receiverUserId(organizerId)
				.senderUserId(sponsorId)
				.message((new StringBuilder("You have a new sponsorship deal for your event ").append(event.title()).append(" check your email for more details ")).toString())
				.read(false)
				.build();
		notificationService.sendNotification(organizerId, notification);
	}
		}
}
