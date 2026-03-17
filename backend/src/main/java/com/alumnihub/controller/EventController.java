package com.alumnihub.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alumnihub.entity.Event;
import com.alumnihub.repository.EventRepository;

@RestController
@RequestMapping("/api/events")
@CrossOrigin(origins = "*")
public class EventController {
    
    private final EventRepository eventRepository;
    
    public EventController(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }
    
    @GetMapping
    public ResponseEntity<List<Event>> getAllEvents(
            @RequestParam(required = false) String category
    ) {
        List<Event> events;
        
        if (category != null) {
            events = eventRepository.findWithFilters(LocalDateTime.now(), category);
        } else {
            events = eventRepository.findUpcomingEvents(LocalDateTime.now());
        }
        
        return ResponseEntity.ok(events);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Event> getEventById(@PathVariable Long id) {
        return eventRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Event> createEvent(@RequestBody Event event) {
        Event saved = eventRepository.save(event);
        return ResponseEntity.ok(saved);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Event> updateEvent(@PathVariable Long id, @RequestBody Event eventDetails) {
        return eventRepository.findById(id)
                .map(event -> {
                    event.setTitle(eventDetails.getTitle());
                    event.setDescription(eventDetails.getDescription());
                    event.setEventDate(eventDetails.getEventDate());
                    event.setLocation(eventDetails.getLocation());
                    event.setIsVirtual(eventDetails.getIsVirtual());
                    event.setCategory(eventDetails.getCategory());
                    event.setMaxAttendees(eventDetails.getMaxAttendees());
                    Event updated = eventRepository.save(event);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping("/{id}/rsvp")
    public ResponseEntity<Event> rsvpEvent(@PathVariable Long id) {
        return eventRepository.findById(id)
                .map(event -> {
                    if (event.getAttendeeCount() == null) {
                        event.setAttendeeCount(0);
                    }
                    event.setAttendeeCount(event.getAttendeeCount() + 1);
                    Event updated = eventRepository.save(event);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        if (eventRepository.existsById(id)) {
            eventRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
