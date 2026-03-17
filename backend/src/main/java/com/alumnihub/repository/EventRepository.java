package com.alumnihub.repository;

import com.alumnihub.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    
    List<Event> findByCategory(String category);
    
    List<Event> findByIsVirtual(Boolean isVirtual);
    
    @Query("SELECT e FROM Event e WHERE e.eventDate >= :now ORDER BY e.eventDate ASC")
    List<Event> findUpcomingEvents(@Param("now") LocalDateTime now);
    
    @Query("SELECT e FROM Event e WHERE e.eventDate >= :now AND " +
           "(:category IS NULL OR e.category = :category)")
    List<Event> findWithFilters(
            @Param("now") LocalDateTime now,
            @Param("category") String category
    );
    
    long countByEventDateAfter(LocalDateTime date);
}
