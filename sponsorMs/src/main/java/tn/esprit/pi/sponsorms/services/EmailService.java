package tn.esprit.pi.sponsorms.services;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import tn.starter.shared.common.utils.PdfGenerator;
import java.io.IOException;

@Service
@RequiredArgsConstructor
public class EmailService {
	private final JavaMailSender mailSender;
	private final TemplateEngine templateEngine;
//	public void sendEmail(String to, String subject, String text,String filename,String htmlContent) throws IOException {
//		byte[] pdfBytes = PdfGenerator.generatePdfFromHtml(htmlContent);
//		try {
//			MimeMessage message = mailSender.createMimeMessage();
//			MimeMessageHelper helper = new MimeMessageHelper(message, true,"UTF-8");
//			helper.setTo(to);
//			helper.setSubject(subject);
//			helper.setText(text, true);
//			helper.addAttachment(filename, new ByteArrayResource(pdfBytes));
//			mailSender.send(message);
//		} catch (MessagingException e) {
//			throw new RuntimeException("Failed to send email", e);
//		}
//	}

	public void sendEmail(String to, String subject, String message, String buttonText, String buttonUrl, String filename, String htmlContent) throws IOException {
		byte[] pdfBytes = PdfGenerator.generatePdfFromHtml(htmlContent);
		try {
			MimeMessage mimeMessage = mailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");

			helper.setTo(to);
			helper.setSubject(subject);

			// 🧠 Prepare Thymeleaf context
			Context context = new Context();
			context.setVariable("subject", subject);
			context.setVariable("message", message);
			context.setVariable("buttonText", buttonText);
			context.setVariable("buttonUrl", buttonUrl);

			// 🧠 Render the HTML content from Thymeleaf
			String htmlBody = templateEngine.process("email-template", context);

			// 📩 Set HTML content
			helper.setText(htmlBody, true);

			// 📎 Attach PDF
			helper.addAttachment(filename, new ByteArrayResource(pdfBytes));

			// 🖼️ Embed image with CID
			ClassPathResource logo = new ClassPathResource("static/images/logo.png");
			helper.addInline("logoImage", logo);

			mailSender.send(mimeMessage);
		} catch (MessagingException e) {
			throw new RuntimeException("Failed to send email", e);
		}
}
}