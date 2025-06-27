package tn.esprit.pi.infrastructus_ms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MailService {
    
    private final JavaMailSender mailSender;
    
    public void sendReservationApprovalEmail(String to, String infrastructureName, String startDate, String endDate) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Reservation Approved");
        message.setText(String.format(
            "Your reservation for %s has been approved!\n\nDates: %s to %s\n\nThank you for using our service.",
            infrastructureName, startDate, endDate
        ));
        
        mailSender.send(message);
    }
}
