
package com.example.chatapp.controller;

import com.example.chatapp.dto.MessageResponse;
import com.example.chatapp.dto.SendMessageRequest;
import com.example.chatapp.service.MessageService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    // SEND MESSAGE API
    @PostMapping
    public ResponseEntity<MessageResponse> sendMessage(
            @Valid @RequestBody SendMessageRequest request) {

        MessageResponse response =
                messageService.sendMessage(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // GET CHAT HISTORY API
    @GetMapping("/{user1Id}/{user2Id}")
    public ResponseEntity<List<MessageResponse>> getConversation(
            @PathVariable Long user1Id,
            @PathVariable Long user2Id) {

        List<MessageResponse> messages =
                messageService.getConversation(user1Id, user2Id);

        return ResponseEntity.ok(messages);
    }
}
