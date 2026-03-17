package com.alumnihub.dto;

import java.time.LocalDateTime;

public class MessageDTO {
    private Long id;
    private Long senderId;
    private Long receiverId;
    private String senderName;
    private String senderAvatar;
    private String content;
    private Boolean isRead;
    private LocalDateTime createdAt;
    
    public MessageDTO() {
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
    
    public String getSenderName() {
        return senderName;
    }
    
    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }
    
    public String getSenderAvatar() {
        return senderAvatar;
    }
    
    public void setSenderAvatar(String senderAvatar) {
        this.senderAvatar = senderAvatar;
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
    public static MessageDTOBuilder builder() {
        return new MessageDTOBuilder();
    }
    
    public static class MessageDTOBuilder {
        private Long id;
        private Long senderId;
        private Long receiverId;
        private String senderName;
        private String senderAvatar;
        private String content;
        private Boolean isRead;
        private LocalDateTime createdAt;
        
        public MessageDTOBuilder id(Long id) {
            this.id = id;
            return this;
        }
        
        public MessageDTOBuilder senderId(Long senderId) {
            this.senderId = senderId;
            return this;
        }
        
        public MessageDTOBuilder receiverId(Long receiverId) {
            this.receiverId = receiverId;
            return this;
        }
        
        public MessageDTOBuilder senderName(String senderName) {
            this.senderName = senderName;
            return this;
        }
        
        public MessageDTOBuilder senderAvatar(String senderAvatar) {
            this.senderAvatar = senderAvatar;
            return this;
        }
        
        public MessageDTOBuilder content(String content) {
            this.content = content;
            return this;
        }
        
        public MessageDTOBuilder isRead(Boolean isRead) {
            this.isRead = isRead;
            return this;
        }
        
        public MessageDTOBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        
        public MessageDTO build() {
            MessageDTO dto = new MessageDTO();
            dto.setId(id);
            dto.setSenderId(senderId);
            dto.setReceiverId(receiverId);
            dto.setSenderName(senderName);
            dto.setSenderAvatar(senderAvatar);
            dto.setContent(content);
            dto.setIsRead(isRead);
            dto.setCreatedAt(createdAt);
            return dto;
        }
    }
}
