package com.edxda.senderMail.Helper;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

import com.edxda.senderMail.Dto.EmailSenderDto;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;


@Component
@RequiredArgsConstructor
@Slf4j
public class EmailSenderHelper {
	
	private final JavaMailSender javaMailSender;
	
	@Value("${spring.mail.username}")
    private  String sender;

    public String sendSimpleMail(EmailSenderDto details) {
        try {
            SimpleMailMessage mailMessage = new SimpleMailMessage();

            mailMessage.setFrom(sender);
            mailMessage.setTo(details.getDestinatario() );
            mailMessage.setText(details.getCuerpo());
            mailMessage.setSubject(details.getAsunto());

            javaMailSender.send(mailMessage);
            return "Email sent successfully to : " + details.getDestinatario();
        } catch (Exception e) {
            return "Error while sending mail to " + details.getDestinatario();
        }
    }

}
