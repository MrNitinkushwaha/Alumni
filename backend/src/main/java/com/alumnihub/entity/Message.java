package com.alumnihub.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "messages")
public class Message {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "sender_id", nullable = false)
    private Long senderId;
    
    @Column(name = "receiver_id", nullable = false)
    private Long receiverId;
    
    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;
    
    @Column(name = "is_read")
    private Boolean isRead;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    public Message() {
    }
    
    public Message(Long senderId, Long receiverId, String content) {
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.content = content;
    }
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (isRead == null) {
            isRead = false;
        }
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getSenderId() {
        return senderId;
    }
    
    public void setSenderId(Long senderId) {
        this.senderId = senderId;
    }
    
    public Long getReceiverId() {
        return receiverId;
    }
    
    public void setReceiverId(Long receiverId) {
        this.receiverId = receiverId;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    public Boolean getIsRead() {
        return isRead;
    }
    
    public void setIsRead(Boolean isRead) {
        this.isRead = isRead;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    // Builder pattern
    public static MessageBuilder builder() {
        return new MessageBuilder();
    }
    
    public static class MessageBuilder {
        private Long id;
        private Long senderId;
        private Long receiverId;
        private String content;
        private Boolean isRead;
        private LocalDateTime createdAt;
        
        public MessageBuilder id(Long id) {
            this.id = id;
            return this;
        }
        
        public MessageBuilder senderId(Long senderId) {
            this.senderId = senderId;
            return this;
        }
        
        public MessageBuilder receiverId(Long receiverId) {
            this.receiverId = receiverId;
            return this;
        }
        
        public MessageBuilder content(String content) {
            this.content = content;
            return this;
        }
        
        public MessageBuilder isRead(Boolean isRead) {
            this.isRead = isRead;
            return this;
        }
        
        public MessageBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        
        public Message build() {
            Message message = new Message();
            message.setId(id);
            message.setSenderId(senderId);
            message.setReceiverId(receiverId);
            message.setContent(content);
            message.setIsRead(isRead);
            message.setCreatedAt(createdAt);
            return message;
        }
    }
}
