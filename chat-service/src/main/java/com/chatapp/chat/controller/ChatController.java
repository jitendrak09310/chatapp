package com.chatapp.chat.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chatapp.chat.dto.ChatRequest;
import com.chatapp.chat.entity.Message;
import com.chatapp.chat.service.ChatService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/chat/v1")
@RequiredArgsConstructor
public class ChatController {

	private final ChatService chatService;

	@PostMapping("/send")
	public ResponseEntity<?> sendMessage(@RequestBody ChatRequest request,
			@RequestHeader("X-User-Email") String sender) {

		chatService.sendMessage(sender, request);
		return ResponseEntity.ok("Message sent");
	}

	@GetMapping("/history")
	public List<Message> getHistory(@RequestParam String user1, @RequestParam String user2) {
		return chatService.getChatHistory(user1, user2);
	}
}
