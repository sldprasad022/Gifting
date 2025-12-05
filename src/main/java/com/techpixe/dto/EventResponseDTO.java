package com.techpixe.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import com.techpixe.entity.Event;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventResponseDTO 
{
    private Long eventId;
    private String eventName;
    private String eventType;
    private LocalDate eventDate;
    private LocalTime eventTime;
    private String location;
    private String hostName;
    private String contactEmail;
    private String contactNumber;
    private String description;
    private String shareableLink;
    private Long eventCreatorId;
    
    // 🆕 Added fields
    private LocalDate expiryDate;
    private LocalTime expiryTime;
    
    
    public static EventResponseDTO fromEntity(Event event)
    {
    	return new EventResponseDTO(event.getEventId(),event.getEventName(),event.getEventType(),event.getEventDate(),event.getEventTime(),event.getLocation(),
    			event.getHostName(),event.getContactEmail(),event.getContactNumber(),event.getDescription(),event.getShareableLink(),event.getEventCreator().getEventCreatorId(),event.getExpiryDate(),event.getExpiryTime());
    }
    
    public static Page<EventResponseDTO> fromEntityPage(Page<Event> eventPage)
    {
    	List<EventResponseDTO> data = eventPage.getContent()
    				.stream()
    				.map(EventResponseDTO :: fromEntity)
    				.collect(Collectors.toList());
    	
    	return new PageImpl<>(data, eventPage.getPageable(), eventPage.getTotalElements());
    }
    
}