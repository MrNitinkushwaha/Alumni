package com.alumnihub.dto;

import java.time.LocalDateTime;

public class EventDTO {
    private Long id;
    private String title;
    private String description;
    private LocalDateTime eventDate;
    private String location;
    private Boolean isVirtual;
    private String category;
    private String imageUrl;
    private Integer maxAttendees;
    private Integer attendeeCount;
    private String organizer;
    private LocalDateTime createdAt;
    
    public EventDTO() {
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public LocalDateTime getEventDate() {
        return eventDate;
    }
    
    public void setEventDate(LocalDateTime eventDate) {
        this.eventDate = eventDate;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public Boolean getIsVirtual() {
        return isVirtual;
    }
    
    public void setIsVirtual(Boolean isVirtual) {
        this.isVirtual = isVirtual;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public String getImageUrl() {
        return imageUrl;
    }
    
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    
    public Integer getMaxAttendees() {
        return maxAttendees;
    }
    
    public void setMaxAttendees(Integer maxAttendees) {
        this.maxAttendees = maxAttendees;
    }
    
    public Integer getAttendeeCount() {
        return attendeeCount;
    }
    
    public void setAttendeeCount(Integer attendeeCount) {
        this.attendeeCount = attendeeCount;
    }
    
    public String getOrganizer() {
        return organizer;
    }
    
    public void setOrganizer(String organizer) {
        this.organizer = organizer;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    // Builder pattern
    public static EventDTOBuilder builder() {
        return new EventDTOBuilder();
    }
    
    public static class EventDTOBuilder {
        private Long id;
        private String title;
        private String description;
        private LocalDateTime eventDate;
        private String location;
        private Boolean isVirtual;
        private String category;
        private String imageUrl;
        private Integer maxAttendees;
        private Integer attendeeCount;
        private String organizer;
        private LocalDateTime createdAt;
        
        public EventDTOBuilder id(Long id) {
            this.id = id;
            return this;
        }
        
        public EventDTOBuilder title(String title) {
            this.title = title;
            return this;
        }
        
        public EventDTOBuilder description(String description) {
            this.description = description;
            return this;
        }
        
        public EventDTOBuilder eventDate(LocalDateTime eventDate) {
            this.eventDate = eventDate;
            return this;
        }
        
        public EventDTOBuilder location(String location) {
            this.location = location;
            return this;
        }
        
        public EventDTOBuilder isVirtual(Boolean isVirtual) {
            this.isVirtual = isVirtual;
            return this;
        }
        
        public EventDTOBuilder category(String category) {
            this.category = category;
            return this;
        }
        
        public EventDTOBuilder imageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
            return this;
        }
        
        public EventDTOBuilder maxAttendees(Integer maxAttendees) {
            this.maxAttendees = maxAttendees;
            return this;
        }
        
        public EventDTOBuilder attendeeCount(Integer attendeeCount) {
            this.attendeeCount = attendeeCount;
            return this;
        }
        
        public EventDTOBuilder organizer(String organizer) {
            this.organizer = organizer;
            return this;
        }
        
        public EventDTOBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        
        public EventDTO build() {
            EventDTO dto = new EventDTO();
            dto.setId(id);
            dto.setTitle(title);
            dto.setDescription(description);
            dto.setEventDate(eventDate);
            dto.setLocation(location);
            dto.setIsVirtual(isVirtual);
            dto.setCategory(category);
            dto.setImageUrl(imageUrl);
            dto.setMaxAttendees(maxAttendees);
            dto.setAttendeeCount(attendeeCount);
            dto.setOrganizer(organizer);
            dto.setCreatedAt(createdAt);
            return dto;
        }
    }
}
