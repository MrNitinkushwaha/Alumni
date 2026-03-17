package com.alumnihub.controller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alumnihub.dto.MessageDTO;
import com.alumnihub.entity.Message;
import com.alumnihub.entity.User;
import com.alumnihub.repository.MessageRepository;
import com.alumnihub.repository.UserRepository;

@RestController
@RequestMapping("/api/messages")
@CrossOrigin(origins = "*")
public class MessageController {
    
    private final MessageRepository messageRepository;
    private final UserRepository userRepository;
    
    public MessageController(MessageRepository messageRepository, UserRepository userRepository) {
        this.messageRepository = messageRepository;
        this.userRepository = userRepository;
    }
    
    @GetMapping("/conversation/{userId1}/{userId2}")
    public ResponseEntity<List<MessageDTO>> getConversation(
            @PathVariable Long userId1, 
            @PathVariable Long userId2) {
        List<Message> messages = messageRepository.findConversation(userId1, userId2);
        
        List<MessageDTO> messageDTOs = messages.stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(messageDTOs);
    }
    
    @GetMapping("/conversations/{userId}")
    public ResponseEntity<List<Map<String, Object>>> getConversations(@PathVariable Long userId) {
        List<Message> messages = messageRepository.findConversationsForUser(userId);
        
        // Group by other user and get latest message
        // This is simplified - in production you'd have a Conversation entity
        return ResponseEntity.ok(List.of());
    }
    
    @PostMapping
    public ResponseEntity<MessageDTO> sendMessage(@RequestBody Map<String, Object> payload) {
        Long senderId = ((Number) payload.get("senderId")).longValue();
        Long receiverId = ((Number) payload.get("receiverId")).longValue();
        String content = (String) payload.get("content");
        
        Message message = Message.builder()
                .senderId(senderId)
                .receiverId(receiverId)
                .content(content)
                .isRead(false)
                .build();
        
        Message saved = messageRepository.save(message);
        return ResponseEntity.ok(mapToDTO(saved));
    }
    
    @PutMapping("/{id}/read")
    public ResponseEntity<Void> markAsRead(@PathVariable Long id) {
        Message message = messageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Message not found"));
        message.setIsRead(true);
        messageRepository.save(message);
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/unread/{userId}")
    public ResponseEntity<Long> getUnreadCount(@PathVariable Long userId) {
        return ResponseEntity.ok(messageRepository.countUnreadMessages(userId));
    }
    
    private MessageDTO mapToDTO(Message message) {
        User sender = userRepository.findById(message.getSenderId()).orElse(null);
        
        return MessageDTO.builder()
                .id(message.getId())
                .senderId(message.getSenderId())
                .receiverId(message.getReceiverId())
                .senderName(sender != null ? sender.getName() : "Unknown")
                .senderAvatar(sender != null ? sender.getAvatar() : null)
                .content(message.getContent())
                .isRead(message.getIsRead())
                .createdAt(message.getCreatedAt())
                .build();
    }
}
