package com.edxda.senderMail.Dto;

import lombok.Data;

@Data
public class EmailSenderDto {
	
	private String destinatario;
	private String asunto;
	private String cuerpo;

}
