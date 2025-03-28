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

	public void sendSponsorshipConfirmation(String to,String sponsorName, String dealDetails) {
		try {
			MimeMessage message = mailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(message, true);

			helper.setTo(to);
			helper.setSubject("🎉 Sponsorship Deal Confirmation");
			helper.setText(
					"<h2>Thank you, " + sponsorName + "!</h2>" +
							"<p>Your sponsorship deal has been confirmed.</p>" +
							"<p><strong>Details:</strong> " + dealDetails + "</p>" +
							"<p>Best Regards,<br/>The Sponsorship Team</p>",
					true // Enable HTML
			);

			mailSender.send(message);
		} catch (MessagingException e) {
			throw new RuntimeException("Failed to send email", e);
		}
	}
}
