package com.techpixe.dto;

import lombok.Data;

@Data
public class EventCreatorsCountDTO 
{
	private Long totalEventCreatorsCount;
	
	private Long totalActiveEventCreatorsCount;
	
	private Long totalInActiveEventCreatorsCount;	
}
