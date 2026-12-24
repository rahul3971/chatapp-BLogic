
package com.example.chatapp.service;

import com.example.chatapp.dto.MessageResponse;
import com.example.chatapp.dto.SendMessageRequest;
import com.example.chatapp.model.Message;
import com.example.chatapp.repository.MessageRepository;
import com.example.chatapp.repository.UserRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class MessageService {

    private final MessageRepository messageRepository;
    private final UserRepository userRepository;

    public MessageService(
            MessageRepository messageRepository,
            UserRepository userRepository) {

        this.messageRepository = messageRepository;
        this.userRepository = userRepository;
    }

    // SEND MESSAGE

    public MessageResponse sendMessage(
            SendMessageRequest request) {

        // Check whether sender exists
        if (!userRepository.existsById(request.getSenderId())) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Sender not found"
            );
        }

        // Check whether receiver exists
        if (!userRepository.existsById(request.getReceiverId())) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Receiver not found"
            );
        }

        // Create message object
        Message message = new Message(
                request.getSenderId(),
                request.getReceiverId(),
                request.getContent()
        );

        // Save message in database
        Message savedMessage = messageRepository.save(message);

        return convertToResponse(savedMessage);
    }

    // GET CONVERSATION HISTORY

    public List<MessageResponse> getConversation(
            Long user1Id, Long user2Id) {

        if (!userRepository.existsById(user1Id) ||
                !userRepository.existsById(user2Id)) {

            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "One or both users not found"
            );
        }

        List<Message> messages =
                messageRepository.findConversation(user1Id, user2Id);

        return messages.stream()
                .map(this::convertToResponse)
                .toList();
    }

    // CONVERT MESSAGE ENTITY TO RESPONSE DTO

    private MessageResponse convertToResponse(Message message) {

        return new MessageResponse(
                message.getId(),
                message.getSenderId(),
                message.getReceiverId(),
                message.getContent(),
                message.getCreatedAt()
        );
    }
}
