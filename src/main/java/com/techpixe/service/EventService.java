package com.techpixe.service;

import org.springframework.data.domain.Page;

import com.techpixe.dto.CreateEventRequestDTO;
import com.techpixe.dto.EventResponseDTO;

public interface EventService 
{	
    EventResponseDTO createEvent(CreateEventRequestDTO dto, Long creatorId);
    
 // 🆕 New method
    EventResponseDTO getEventById(Long eventId);
    
    Page<EventResponseDTO> getAllEventsOfEventCreators(Long eventCreatorId, int page, int size);
    
    
}