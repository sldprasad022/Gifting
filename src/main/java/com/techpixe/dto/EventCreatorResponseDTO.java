package com.techpixe.dto;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import com.techpixe.entity.EventCreater;
import com.techpixe.enums.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventCreatorResponseDTO 
{
	private Long eventCreatorId;
	
	private String mobileNumber;
	
	private boolean isMoblieNumberVerified;
	
	private boolean isProfileCompleted;
	
	private Role role;
	
	private boolean isActiveEventCreatorStatus;
	
	public static EventCreatorResponseDTO fromEntity(EventCreater eventCreater)
	{
		return new EventCreatorResponseDTO(eventCreater.getEventCreatorId(),eventCreater.getMobileNumber(), eventCreater.isMoblieNumberVerified(),eventCreater.isProfileCompleted(),eventCreater.getRole(),eventCreater.isActiveEventCreatorStatus());
	}
	
	public static Page<EventCreatorResponseDTO> fromEntityPage(Page<EventCreater> eventCreatorPage)
	{
		List<EventCreatorResponseDTO> content  = eventCreatorPage.getContent().stream()
												.map(EventCreatorResponseDTO :: fromEntity)
												.collect(Collectors.toList());
		
		return new PageImpl<>(content, eventCreatorPage.getPageable(), eventCreatorPage.getTotalElements());
	}
	
	public static Page<EventCreatorResponseDTO> fromEntityPage1(Page<EventCreater> eventCreatorPage)
	{
		List<EventCreatorResponseDTO> content = eventCreatorPage.getContent()
																.stream()
																.map(eventCreator->EventCreatorResponseDTO.fromEntity(eventCreator))
																.collect(Collectors.toList());
		
		return new PageImpl<>(content, eventCreatorPage.getPageable(),eventCreatorPage.getTotalElements());
	}
	
	
}
