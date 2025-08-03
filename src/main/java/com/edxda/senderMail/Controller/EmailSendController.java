package com.edxda.senderMail.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.edxda.senderMail.Dto.EmailSenderDto;
import com.edxda.senderMail.Helper.EmailSenderHelper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequiredArgsConstructor
@Slf4j
public class EmailSendController {
	
    private final EmailSenderHelper emailSenderHelper;

    @PostMapping("/send-email")
    public String sendEmail(@RequestBody EmailSenderDto emailSenderDTO) {
        System.out.println(emailSenderDTO.toString());
        return emailSenderHelper.sendSimpleMail(emailSenderDTO);
    }

}
