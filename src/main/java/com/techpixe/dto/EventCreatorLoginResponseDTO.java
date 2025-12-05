package com.techpixe.dto;

import com.techpixe.entity.EventCreater;
import com.techpixe.enums.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventCreatorLoginResponseDTO 
{
	private String token;
	
	private EventCreatorResponseDTO eventCreatorResponseDTO;
}
