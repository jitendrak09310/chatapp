package com.chatapp.chat.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.chatapp.chat.entity.Message;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {

	List<Message> findBySenderAndReceiverOrReceiverAndSender(String sender, String receiver, String receiver2,
			String sender2);
}