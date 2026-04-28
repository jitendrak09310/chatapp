package com.chatapp.chat.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.chatapp.chat.dto.ChatRequest;
import com.chatapp.chat.dto.ChatResponse;
import com.chatapp.chat.entity.Message;
import com.chatapp.chat.repository.MessageRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChatService {

	private final MessageRepository messageRepository;

	public ChatResponse sendMessage(String sender, ChatRequest request) {

		if (request.getReceiver() == null || request.getContent() == null) {
			throw new RuntimeException("Invalid message");
		}

		Message message = new Message();
		message.setSender(sender);
		message.setReceiver(request.getReceiver());
		message.setContent(request.getContent());
		message.setTimestamp(LocalDateTime.now());

		Message saved = messageRepository.save(message);
		return new ChatResponse("SENT", saved.getId().toString());
	}

	public List<Message> getChatHistory(String user1, String user2) {
		return messageRepository.findBySenderAndReceiverOrReceiverAndSender(user1, user2, user1, user2);
	}
}
