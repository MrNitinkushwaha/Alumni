package com.alumnihub.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "events")
public class Event {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String title;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "event_date")
    private LocalDateTime eventDate;
    
    private String location;
    
    @Column(name = "is_virtual")
    private Boolean isVirtual;
    
    private String category; // Reunion, Networking, Workshop, Sports, Mentorship
    
    @Column(name = "image_url")
    private String imageUrl;
    
    @Column(name = "max_attendees")
    private Integer maxAttendees;
    
    @Column(name = "attendee_count")
    private Integer attendeeCount;
    
    private String organizer;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    public Event() {
    }
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        if (attendeeCount == null) attendeeCount = 0;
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
    public static EventBuilder builder() {
        return new EventBuilder();
    }
    
    public static class EventBuilder {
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
        
        public EventBuilder id(Long id) {
            this.id = id;
            return this;
        }
        
        public EventBuilder title(String title) {
            this.title = title;
            return this;
        }
        
        public EventBuilder description(String description) {
            this.description = description;
            return this;
        }
        
        public EventBuilder eventDate(LocalDateTime eventDate) {
            this.eventDate = eventDate;
            return this;
        }
        
        public EventBuilder location(String location) {
            this.location = location;
            return this;
        }
        
        public EventBuilder isVirtual(Boolean isVirtual) {
            this.isVirtual = isVirtual;
            return this;
        }
        
        public EventBuilder category(String category) {
            this.category = category;
            return this;
        }
        
        public EventBuilder imageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
            return this;
        }
        
        public EventBuilder maxAttendees(Integer maxAttendees) {
            this.maxAttendees = maxAttendees;
            return this;
        }
        
        public EventBuilder attendeeCount(Integer attendeeCount) {
            this.attendeeCount = attendeeCount;
            return this;
        }
        
        public EventBuilder organizer(String organizer) {
            this.organizer = organizer;
            return this;
        }
        
        public EventBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        
        public Event build() {
            Event event = new Event();
            event.setId(id);
            event.setTitle(title);
            event.setDescription(description);
            event.setEventDate(eventDate);
            event.setLocation(location);
            event.setIsVirtual(isVirtual);
            event.setCategory(category);
            event.setImageUrl(imageUrl);
            event.setMaxAttendees(maxAttendees);
            event.setAttendeeCount(attendeeCount);
            event.setOrganizer(organizer);
            event.setCreatedAt(createdAt);
            return event;
        }
    }
}
