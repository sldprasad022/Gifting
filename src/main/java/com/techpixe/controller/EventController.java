package com.techpixe.controller;

import com.techpixe.dto.ApiResponse;
import com.techpixe.dto.CreateEventRequestDTO;
import com.techpixe.dto.EventResponseDTO;
import com.techpixe.service.EventService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/events")
@Tag(name="Event", description = "Event Related API's")
public class EventController 
{

    @Autowired
    private EventService eventService;

    @PostMapping("/{eventCreatorId}/create")
    @Operation(summary = "Create a new Event",description = "Creates a new event for the authenticated Event Creator. " +"The `eventCreatorId` must be provided in the request header.")
    public ResponseEntity<ApiResponse<EventResponseDTO>> createEvent(@PathVariable Long eventCreatorId, @Valid @RequestBody CreateEventRequestDTO dto) 
    { 
        EventResponseDTO response = eventService.createEvent(dto, eventCreatorId);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(HttpStatus.CREATED.value(), "Event created successfully!", response));
    }
    
    @GetMapping("/{eventId}")
    @Operation(summary = "Get Event by ID", description = "Fetches an event and checks if the link is expired")
    public ResponseEntity<ApiResponse<EventResponseDTO>> getEventById(@PathVariable Long eventId)
    {
    	EventResponseDTO result = eventService.getEventById(eventId);
    	return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK.value(), "The event link is not expired", result));
    	
    }
}

