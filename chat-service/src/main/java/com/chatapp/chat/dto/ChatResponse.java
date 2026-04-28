package com.chatapp.chat.dto;

import lombok.Data;

@Data
public class ChatResponse {

	public ChatResponse(String status, String messageId) {
		super();
		this.status = status;
		this.messageId = messageId;
	}

	private String status;
	private String messageId;
}
