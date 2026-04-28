package com.chatapp.chat.dto;

import lombok.Data;

@Data
public class ChatRequest {
	private String receiver;
	private String content;
}
