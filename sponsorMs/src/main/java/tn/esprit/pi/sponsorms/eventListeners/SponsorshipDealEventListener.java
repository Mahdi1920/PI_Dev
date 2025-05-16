package tn.esprit.pi.sponsorms.eventListeners;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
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
import tn.esprit.pi.sponsorms.repositories.EventSponsorshipRepository;
import tn.esprit.pi.sponsorms.repositories.SponsorshipDealRepository;
import tn.starter.shared.common.utils.EmailService;
import tn.esprit.pi.sponsorms.services.IEventInterface;
import tn.esprit.pi.sponsorms.services.INotificationInterface;
import tn.starter.shared.common.dto.EventDTO;
import tn.starter.shared.common.enums.Level;
import tn.starter.shared.common.enums.SponsorsheapDealStatus;
import tn.starter.shared.common.utils.KeycloakUtils;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class SponsorshipDealEventListener extends AbstractMongoEventListener<SponsorshipDeal> {
	private final KeycloakUtils keycloakUtils;
	private final EmailService emailService;
	private final INotificationInterface notificationService;
	private final TemplateEngine templateEngine;
	private final IEventInterface eventService;
	private final SponsorshipDealRepository sponsorshipDealRepository;
	private final EventSponsorshipRepository eventSponsorshipRepository;
	private final Validator validator;

	String to;
	String subject;
	String body;
	String buttonUrl;
	String buttonText;
	String filename;
	String pdfContent;
	String sponsorId;
	String sponsorName;
	String organizerId;
	String eventTitle ;
	String organizerName;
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

	// Helper function to validate SponsorshipDeal using Hibernate Validator
	private void validateSponsorshipDeal(SponsorshipDeal deal, boolean skipDateValidation) {
		Set<ConstraintViolation<SponsorshipDeal>> violations = validator.validate(deal);
		if (skipDateValidation) {
			violations = violations.stream()
					.filter(v -> {
						String path = v.getPropertyPath().toString();
						return !path.equals("startDate") && !path.equals("endDate");
					})
					.collect(Collectors.toSet());
		}
		if (!violations.isEmpty()) {
			StringBuilder errorMessage = new StringBuilder("Validation errors: ");
			for (ConstraintViolation<SponsorshipDeal> violation : violations) {
				errorMessage.append(violation.getPropertyPath())
						.append(": ")
						.append(violation.getMessage())
						.append("; ");
			}
			log.error(errorMessage.toString());
			throw new IllegalArgumentException(errorMessage.toString());
		}
	}

	@Override
	public void onBeforeConvert(BeforeConvertEvent<SponsorshipDeal> event) {
		SponsorshipDeal deal = event.getSource();
		boolean skipDateValidation = false;
		if (deal.getId() != null) {
			// Check if status changed
			SponsorshipDeal existing = sponsorshipDealRepository.findById(deal.getId()).orElseThrow(() -> new IllegalArgumentException("Deal not found"));
			if (!Objects.equals(existing.getStatus(), deal.getStatus())) {
				skipDateValidation = true;
			}
		}

		validateSponsorshipDeal(deal, skipDateValidation);
		if (deal.getId() != null) {
			try {
				SponsorshipDeal existingDeal = sponsorshipDealRepository.findById(deal.getId())
						.orElseThrow(() -> new IllegalArgumentException("Deal not found with ID: " + deal.getId()));
				if (existingDeal.getStatus() != SponsorsheapDealStatus.PENDING) {
					throw new IllegalStateException("Update not allowed. Deal must be in PENDING status. Current status: " + existingDeal.getStatus());
				}
				// Proceed with the update (after this check passes)
			} catch (Exception e) {
				throw new RuntimeException("Error while checking deal status before update: " + e.getMessage(), e);
			}
		}

		if (deal.getId() == null) {
			deal.setNew(true);
		}
		if (deal.getStatus() == null) {
			deal.setStatus(SponsorsheapDealStatus.PENDING);
		}

		if (deal.getBenefits() == null) {
			if (deal.getSponsorshipLevel().equals(Level.BRONZE)) {
				List<String> bronzeBenefits = List.of(
						"Logo on event brochures and posters",
						"Social media mentions",
						"Public recognition during the event",
						"Small banner placement at the event"
					);
				deal.setBenefits(bronzeBenefits);
			}
			if (deal.getSponsorshipLevel().equals(Level.SILVER)) {
				List<String> silverBenefits = List.of(
					"Logo on event brochures and posters",
					"Social media mentions",
					"Public recognition during the event",
					"Small banner placement at the event",
					"Complimentary tickets to the event",
					"Prominent branding on event materials",
					"Larger banner placement at key event spots"
				);
				deal.setBenefits(silverBenefits);
			}
			if (deal.getSponsorshipLevel().equals(Level.GOLD)) {
				List<String> goldBenefits = List.of(
				"Media coverage and mentions in press releases",
					"Logo on event brochures and posters",
					"Social media mentions",
					"Public recognition during the event",
					"Small banner placement at the event",
					"Complimentary tickets to the event",
					"Prominent branding on event materials",
					"Larger banner placement at key event spots",
					"Exclusive naming rights to the event or segments",
					"Prime logo placement on event materials and uniforms",
					"VIP access to exclusive event areas and athlete meet-and-greets",
					"Press coverage, interviews, and event mentions",
					"Prominent recognition in event broadcasts",
					"Recognition during the event's closing ceremony",
					"Special branded event merchandise for guests"
				);
				deal.setBenefits(goldBenefits);
			}
			if (deal.getSponsorshipLevel().equals(Level.PLATINUM)) {
				List<String> platinumBenefits = List.of(
					"Media coverage and mentions in press releases",
					"Logo on event brochures and posters",
					"Social media mentions",
					"Public recognition during the event",
					"Small banner placement at the event",
					"Complimentary tickets to the event",
					"Prominent branding on event materials",
					"Larger banner placement at key event spots",
					"Exclusive naming rights to the event or segments",
					"Prime logo placement on event materials and uniforms",
					"VIP access to exclusive event areas and athlete meet-and-greets",
					"Press coverage, interviews, and event mentions",
					"Prominent recognition in event broadcasts",
					"Recognition during the event's closing ceremony",
					"Special branded event merchandise for guests",
					"Title sponsorship of the event",
					"Strategic branding during broadcasts",
					"Exclusive brand integration in key event moments",
					"Press conference participation and interviews",
					"Customized activation and branding at the event",
					"Exclusive event hosting opportunities",
					"Pre-event promotional exposure"
				);
				deal.setBenefits(platinumBenefits);
			}
		}

		if (keycloakUtils.getCurrentUserRoles().contains("ADMIN")) {
			deal.setDiscount(true);
		}
		if (!keycloakUtils.getCurrentUserRoles().contains("ADMIN")) {
			if (deal.getSponsorId() == null) {
				deal.setSponsorId(keycloakUtils.getCurrentUserId());
			}
			if (deal.getSponsorName() == null) {
				deal.setSponsorName(keycloakUtils.getCurrentUserFirstName() + " " + keycloakUtils.getCurrentUserLastName());
			}
			if (deal.getSponsorEmail() == null) {
				deal.setSponsorEmail(keycloakUtils.getCurrentUserEmail());
			}
			if (!deal.isDiscount()) {
				deal.setDiscount(false);
			}
		}
	}

	@Override
	public void onAfterSave(AfterSaveEvent<SponsorshipDeal> eventListener) {
		SponsorshipDeal deal = eventListener.getSource();
		EventDTO event = eventService.retrieveById(deal.getEventId());

		sponsorId = deal.getSponsorId();
		sponsorName = deal.getSponsorName();
		organizerId = event.organizerId();
		eventTitle = event.title();
		organizerName = event.organizerName();

		if (deal.isNew()) {
			if (!keycloakUtils.getCurrentUserRoles().contains("ADMIN")) {
				filename = "Contract " + event.title() + ".pdf";
				pdfContent = generateContractHtml(deal, event);

				// Automatically associate the event and the deal
				EventSponsorship eventSponsorship = EventSponsorship.builder()
						.eventId(event.id())
						.dealId(deal.getId())
						.build();

				eventSponsorshipRepository.save(eventSponsorship);

				// 🔹 Send Pre-Confirmation Email to Sponsor
				try {

					to = deal.getSponsorEmail();
					if (to == null || to.isEmpty()) {
						throw new IllegalStateException("Current user's email is missing.");
					}
					subject = "Sponsorship For " + eventTitle + " Pre-Confirmation";
					body = "<h2>Thank you, " + sponsorName + " !</h2>" +
							"<p>We're excited to let you know that your sponsorship deal has been <strong>pre-confirmed</strong>. 🙌</p>" +
							"<p>The event organizer will now review and either confirm or decline the deal shortly.</p>" +
							"<p><strong>Contract Details:</strong></p>" +
							"<p>" + deal.getContractDetails() + "</p>" +
							"<br/>" +
							"<p>We appreciate your support and look forward to collaborating with you!</p>" +
							"<p>Best regards,<br/>🎯 Street League Team</p>";

					emailService.sendEmail(
							to,
							subject,
							body,
							null,
							null,
							filename,
							pdfContent);
				} catch (
						IOException e) {
					throw new RuntimeException(e);
				}

				// 🔹 Send Email to Event Organizer
				try {
					to = event.organizerEmail();
					if (to == null || to.isEmpty()) {
						throw new IllegalStateException("Current user's email is missing.");
					}
					subject = "📢 New Sponsorship Request for Your Event";
					body = "<h2>Dear " + organizerName + ",</h2>" +
							"<p><strong>" + sponsorName + "</strong> has requested to sponsor your event: <strong>" + eventTitle + "</strong>.</p>" +
							"<p>Please review the request and confirm or reject the sponsorship deal by clicking the button below:</p>" +
							"<br/>" +
							"<p><strong>Best regards,</strong><br/>Street League Team</p>";
					buttonUrl = "http://localhost:4200/#/sponsorship/confirm-deal/" + deal.getId();
					buttonText = "View Deal";

					emailService.sendEmail(
							to,
							subject,
							body,
							buttonText,
							buttonUrl,
							filename,
							pdfContent);
				} catch (IOException e) {
					throw new RuntimeException(e);
				}

				// Notify organizer when a deal is added
				Notification notification = Notification.builder()
						.receiverUserId(organizerId)
						.senderUserId(sponsorId)
						.message((new StringBuilder("You have a new sponsorship request deal for your event ").append(eventTitle).append(" check your email for more details ")).toString())
						.read(false)
						.build();
				notificationService.sendNotification(organizerId, notification);
			}
		}
		else {
			SponsorsheapDealStatus status = deal.getStatus();

			to = deal.getSponsorEmail();
			if (to == null || to.isEmpty()) {
				throw new IllegalStateException("Current user's email is missing.");
			}

			if(SponsorsheapDealStatus.PENDING.equals(status)){
				// 🔹 Send Pre-Confirmation Email to Sponsor
				try {

					to = deal.getSponsorEmail();
					if (to == null || to.isEmpty()) {
						throw new IllegalStateException("Current user's email is missing.");
					}
					subject = "Sponsorship For " + eventTitle + " Pre-Confirmation";
					body = "<h2>Thank you, " + sponsorName + " !</h2>" +
							"<p>We're excited to let you know that your sponsorship deal has been <strong>pre-confirmed</strong>. 🙌</p>" +
							"<p>The event organizer will now review and either confirm or decline the deal shortly.</p>" +
							"<p><strong>Contract Details:</strong></p>" +
							"<p>" + deal.getContractDetails() + "</p>" +
							"<br/>" +
							"<p>We appreciate your support and look forward to collaborating with you!</p>" +
							"<p>Best regards,<br/>🎯 Street League Team</p>";

					emailService.sendEmail(
							to,
							subject,
							body,
							null,
							null,
							filename,
							pdfContent);
				} catch (
						IOException e) {
					throw new RuntimeException(e);
				}

				// 🔹 Send Email to Event Organizer
				try {
					to = event.organizerEmail();
					if (to == null || to.isEmpty()) {
						throw new IllegalStateException("Current user's email is missing.");
					}
					subject = "📢 New Sponsorship Request for Your Event";
					body = "<h2>Dear " + organizerName + ",</h2>" +
							"<p><strong>" + sponsorName + "</strong> has requested to sponsor your event: <strong>" + eventTitle + "</strong>.</p>" +
							"<p>Please review the request and confirm or reject the sponsorship deal by clicking the button below:</p>" +
							"<br/>" +
							"<p><strong>Best regards,</strong><br/>Street League Team</p>";
					buttonUrl = "http://localhost:4200/#/sponsorship/confirm-deal/" + deal.getId();
					buttonText = "View Deal";

					emailService.sendEmail(
							to,
							subject,
							body,
							buttonText,
							buttonUrl,
							filename,
							pdfContent);
				} catch (IOException e) {
					throw new RuntimeException(e);
				}

				// Notify organizer when a deal is added
				Notification notification = Notification.builder()
						.receiverUserId(organizerId)
						.senderUserId(sponsorId)
						.message((new StringBuilder("You have a new sponsorship request deal for your event ").append(eventTitle).append(" check your email for more details ")).toString())
						.read(false)
						.build();
				notificationService.sendNotification(organizerId, notification);
			}
			if (SponsorsheapDealStatus.CONFIRMED.equals(status)) {
				try {
					subject = "🎉 Congratulations! Your Sponsorship Deal For " + eventTitle + " Has Been Confirmed ✔️";
					body = "<h2>Congratulations, " + sponsorName + " 🎊</h2>" +
							"<p>We're thrilled to let you know that your sponsorship deal has been <strong>successfully confirmed</strong>! 🥳</p>" +
							"<p>Thank you for partnering with us and supporting the Street League initiative. 🙌</p>" +
							"<p><strong>We're excited to move forward with you!</strong></p>" +
							"<br/>" +
							"<p>Best regards,<br/>Street League Team</p>";
					emailService.sendEmail(
							to,
							subject,
							body,
							null,
							null,
							null,
							null);
				} catch (
						IOException e) {
					throw new RuntimeException(e);
				}
				// Notify sponsor when a deal is confirmed
				Notification notification =Notification.builder()
						.receiverUserId(sponsorId)
						.senderUserId(organizerId)
						.message((new StringBuilder("Your Sponsorship Deal For Event ").append(eventTitle).append(" Is Confirmed ")).toString())
						.read(false)
						.build();
				notificationService.sendNotification(sponsorId, notification);
			}
			if (SponsorsheapDealStatus.REJECTED.equals(status)) {
				try {
					subject = "⚠️ Update on Your Sponsorship Deal Request";
					body = "<h2>Hello, " + sponsorName + "</h2>" +
							"<p>Thank you for your interest in partnering with us.</p>" +
							"<p>After careful consideration, we regret to inform you that your sponsorship deal for " + eventTitle + " has been <strong>declined</strong> by the event organizer. ❌</p>" +
							"<p>Please don’t hesitate to reach out if you have any questions or would like to explore other partnership opportunities in the future. 🤝</p>" +
							"<br/>" +
							"<p>We truly appreciate your support and hope to collaborate with you soon.</p>" +
							"<p>Best regards,<br/>Street League Team</p>";

					emailService.sendEmail(
							to,
							subject,
							body,
							null,
							null,
							null,
							null
					);
				} catch (IOException e) {
					throw new RuntimeException(e);
				}
				// Notify sponsor when a deal is rejected
				Notification notification =Notification.builder()
						.receiverUserId(sponsorId)
						.senderUserId(organizerId)
						.message((new StringBuilder("Your Sponsorship Deal For Event ").append(eventTitle).append(" Is Rejected ")).toString())
						.read(false)
						.build();
				notificationService.sendNotification(sponsorId, notification);
			}
		}
	}
}