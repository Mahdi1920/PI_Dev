package tn.esprit.pi.sponsorms.services;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {
	private final JavaMailSender mailSender;

//	public void sendSponsorshipConfirmation(String to,String sponsorName, String dealDetails) {
//		try {
//			MimeMessage message = mailSender.createMimeMessage();
//			MimeMessageHelper helper = new MimeMessageHelper(message, true);
//
//			helper.setTo(to);
//			helper.setSubject("🎉 Sponsorship Deal Confirmation");
//			helper.setText(
//					"<h2>Thank you, " + sponsorName + "!</h2>" +
//							"<p>Your sponsorship deal has been confirmed.</p>" +
//							"<p><strong>Details:</strong> " + dealDetails + "</p>" +
//							"<p>Best Regards,<br/>The Sponsorship Team</p>",
//					true // Enable HTML
//			);
//
//			mailSender.send(message);
//		} catch (MessagingException e) {
//			throw new RuntimeException("Failed to send email", e);
//		}
//	}
//
//	public void notifyOrganizerOfSponsorship(String organizerEmail, String sponsorName, String eventTitle) {
//		String subject = "New Sponsorship for Your Event: " + eventTitle;
//		String message = "Dear Organizer,\n\n" +
//				sponsorName + " has agreed to sponsor your event: " + eventTitle + ".\n\n" +
//				"Best regards,\nEvent Sponsorship Team";
//
//		mailSender.send(organizerEmail, subject, message);
//	}

	public void sendEmail(String to, String subject, String text) {
		try {
			MimeMessage message = mailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(message, true);
			helper.setTo(to);
			helper.setSubject(subject);
			helper.setText(text, false);
			mailSender.send(message);
		} catch (MessagingException e) {
			throw new RuntimeException("Failed to send email", e);
		}
	}
}
