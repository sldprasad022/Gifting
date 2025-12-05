package com.techpixe.serviceImpl;

import com.techpixe.dto.CreateEventRequestDTO;
import com.techpixe.dto.EventPaymentUsersDetailsResponseDTO;
import com.techpixe.dto.EventResponseDTO;
import com.techpixe.entity.Event;
import com.techpixe.entity.EventCreater;
import com.techpixe.exception.EventNotFoundException;
import com.techpixe.exception.LinkExpiredException;
import com.techpixe.exception.UserNotFoundException;
import com.techpixe.repository.EventCreatorRepository;
import com.techpixe.repository.EventRepository;
import com.techpixe.service.EventService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EventServiceImpl implements EventService 
{

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private EventCreatorRepository eventCreatorRepository;

//    @Override
//    public EventResponseDTO createEvent(CreateEventRequestDTO dto, Long creatorId) 
//    {
//        EventCreater creator = eventCreatorRepository.findById(creatorId)
//                							.orElseThrow(() -> new UserNotFoundException("User not found"));
//        System.out.println(29);
//        Event event = new Event();
//        event.setEventName(dto.getEventName());
//        event.setEventType(dto.getEventType());
//        event.setEventDate(dto.getEventDate());
//        event.setEventTime(dto.getEventTime());
//        event.setLocation(dto.getLocation());
//        event.setHostName(dto.getHostName());
//        event.setContactEmail(dto.getContactEmail());
//        event.setContactNumber(dto.getContactNumber());
//        event.setDescription(dto.getDescription());
//        event.setCreatedBy(creator);
//        System.out.println(41);
//        // Generate Shareable Link
//        String slug = dto.getEventName().toLowerCase().replaceAll("\\s+", "-") + "-" + System.currentTimeMillis();
//        String shareableLink = "https://localhost:3000/event/" + slug;
//        event.setShareableLink(shareableLink);
//
//        event = eventRepository.save(event);
//        System.out.println(48);
//        EventResponseDTO response = new EventResponseDTO();
//        response.setId(event.getId());
//        response.setEventName(event.getEventName());
//        response.setEventType(event.getEventType());
//        response.setEventDate(event.getEventDate());
//        response.setEventTime(event.getEventTime());
//        response.setLocation(event.getLocation());
//        response.setHostName(event.getHostName());
//        response.setContactEmail(event.getContactEmail());
//        response.setContactNumber(event.getContactNumber());
//        response.setDescription(event.getDescription());
//        response.setShareableLink(event.getShareableLink());
//        response.setCreatedBy(creatorId);
//        System.out.println(62);
//        return response;
//    }
    
    
    
//    @Override
//    public EventResponseDTO createEvent(CreateEventRequestDTO dto, Long creatorId) 
//    {
//        EventCreater creator = eventCreatorRepository.findById(creatorId)
//                .orElseThrow(() -> new UserNotFoundException("User not found"));
//
//        Event event = new Event();
//        event.setEventName(dto.getEventName());
//        event.setEventType(dto.getEventType());
//        event.setEventDate(dto.getEventDate());
//        event.setEventTime(dto.getEventTime());
//        event.setLocation(dto.getLocation());
//        event.setHostName(dto.getHostName());
//        event.setContactEmail(dto.getContactEmail());
//        event.setContactNumber(dto.getContactNumber());
//        event.setDescription(dto.getDescription());
//        event.setEventCreatorId(creator);
//
//        // Set expiry date/time — same date at 11:59 PM
//        LocalDate expiryDate = dto.getEventDate();
//        LocalTime expiryTime = LocalTime.of(23, 59, 0);
//        event.setExpiryDate(expiryDate);
//        event.setExpiryTime(expiryTime);
//
//        // Save once to get event ID
//        event = eventRepository.save(event);
//
//        // Generate shareable link
//        String eventStatus = "ACTIVE";
//        String formattedName = dto.getEventName()
//                .toLowerCase()
//                .replaceAll("\\s+", "-")
//                .replaceAll("[^a-z0-9\\-]", "");
//
//        String shareableLink = String.format(
//                "http://localhost:3000/%d/%s/%s/%s/%s",
//                event.getId(),
//                formattedName,
//                eventStatus,
//                expiryDate,
//                expiryTime
//        );
//
//        event.setShareableLink(shareableLink);
//        eventRepository.save(event);
//
//        // Build response
//        EventResponseDTO response = new EventResponseDTO();
//        response.setId(event.getId());
//        response.setEventName(event.getEventName());
//        response.setEventType(event.getEventType());
//        response.setEventDate(event.getEventDate());
//        response.setEventTime(event.getEventTime());
//        response.setLocation(event.getLocation());
//        response.setHostName(event.getHostName());
//        response.setContactEmail(event.getContactEmail());
//        response.setContactNumber(event.getContactNumber());
//        response.setDescription(event.getDescription());
//        response.setShareableLink(event.getShareableLink());
//        response.setCreatedBy(creatorId);
//        response.setExpiryDate(event.getExpiryDate());
//        response.setExpiryTime(event.getExpiryTime());
//
//        return response;
//    }
    
    
    @Override
    public EventResponseDTO createEvent(CreateEventRequestDTO dto, Long eventCreatorId) 
    {
        EventCreater eventCreator = eventCreatorRepository.findById(eventCreatorId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        
        

        Event event = new Event();
        event.setEventName(dto.getEventName());
        event.setEventType(dto.getEventType());
        event.setEventDate(dto.getEventDate());
        event.setEventTime(dto.getEventTime());
        event.setLocation(dto.getLocation());
        event.setHostName(dto.getHostName());
        event.setContactEmail(dto.getContactEmail());
        event.setContactNumber(dto.getContactNumber());
        event.setDescription(dto.getDescription());
        event.setEventCreator(eventCreator);

        // Set expiry date/time — same date at 11:59 PM
        LocalDate expiryDate = dto.getEventDate();
        LocalTime expiryTime = LocalTime.of(23, 59, 0);
        event.setExpiryDate(expiryDate);
        event.setExpiryTime(expiryTime);

        // Save once to get event ID
        event = eventRepository.save(event);

        // Generate shareable link (without event status)
        
        
        String formattedName = dto.getEventName()
                .toLowerCase()
                .replaceAll("\\s+", "-")
                .replaceAll("[^a-z0-9\\-]", ""); // remove special characters

     // 🆕 Updated link → includes eventCreatorId
        String shareableLink = String.format(
                "http://localhost:3000/%d/%d/%s/%s/%s",
                eventCreatorId,      // <── ADDED
                event.getEventId(),
                formattedName,
                expiryDate,
                expiryTime
        );

        event.setShareableLink(shareableLink);
        eventRepository.save(event);

        // Build response DTO
        EventResponseDTO response = new EventResponseDTO();
        response.setEventId(event.getEventId());
        response.setEventName(event.getEventName());
        response.setEventType(event.getEventType());
        response.setEventDate(event.getEventDate());
        response.setEventTime(event.getEventTime());
        response.setLocation(event.getLocation());
        response.setHostName(event.getHostName());
        response.setContactEmail(event.getContactEmail());
        response.setContactNumber(event.getContactNumber());
        response.setDescription(event.getDescription());
        response.setShareableLink(event.getShareableLink());
        response.setEventCreatorId(eventCreatorId);
        response.setExpiryDate(event.getExpiryDate());
        response.setExpiryTime(event.getExpiryTime());

        return response;
    }

    @Override
    public EventResponseDTO getEventById(Long eventId) 
    {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new EventNotFoundException("Event not found with id: " + eventId));

        // --- Check if link is expired ---
        LocalDateTime currentDateTime = LocalDateTime.now();
        LocalDateTime expiryDateTime = LocalDateTime.of(event.getExpiryDate(), event.getExpiryTime());

        if (currentDateTime.isAfter(expiryDateTime)) 
        {
            throw new LinkExpiredException("This event link has expired on " + expiryDateTime);
        }

        // --- Build Response ---
        EventResponseDTO response = new EventResponseDTO();
        response.setEventId(event.getEventId());
        response.setEventName(event.getEventName());
        response.setEventType(event.getEventType());
        response.setEventDate(event.getEventDate());
        response.setEventTime(event.getEventTime());
        response.setExpiryDate(event.getExpiryDate());
        response.setExpiryTime(event.getExpiryTime());
        response.setLocation(event.getLocation());
        response.setHostName(event.getHostName());
        response.setContactEmail(event.getContactEmail());
        response.setContactNumber(event.getContactNumber());
        response.setDescription(event.getDescription());
        response.setShareableLink(event.getShareableLink());
        response.setEventCreatorId(event.getEventCreator().getEventCreatorId());

        return response;
    }

	@Override
	public Page<EventResponseDTO> getAllEventsOfEventCreators(Long eventCreatorId, int page, int size) 
	{
		Pageable pageable = PageRequest.of(page, size, Sort.by("eventId").ascending());
		Page<Event> data= eventRepository.findByEventCreatorEventCreatorId(eventCreatorId, pageable);
		Page<EventResponseDTO> paginatedData = EventResponseDTO.fromEntityPage(data);
		return paginatedData;
	}

	

    
}