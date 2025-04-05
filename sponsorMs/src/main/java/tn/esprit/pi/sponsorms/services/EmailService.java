package tn.esprit.pi.sponsorms.services;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import tn.starter.shared.common.utils.PdfGenerator;
import java.io.IOException;

@Service
@RequiredArgsConstructor
public class EmailService {
	private final JavaMailSender mailSender;

	public void sendEmail(String to, String subject, String text,String filename,String htmlContent) throws IOException {
		byte[] pdfBytes = PdfGenerator.generatePdfFromHtml(htmlContent);
		try {
			MimeMessage message = mailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(message, true,"UTF-8");
			helper.setTo(to);
			helper.setSubject(subject);
			helper.setText(text, true);
			helper.addAttachment(filename, new ByteArrayResource(pdfBytes));
			mailSender.send(message);
		} catch (MessagingException e) {
			throw new RuntimeException("Failed to send email", e);
		}
	}


}
