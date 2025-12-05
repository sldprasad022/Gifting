package com.techpixe.service;

import com.techpixe.dto.BankDetailsCreateRequestDTO;
import com.techpixe.dto.BankDetailsResponseDTO;

public interface BankDetailsForEventCreatorService 
{
	public void saveBankDetails(Long eventCreatorId,BankDetailsCreateRequestDTO bankDetailsCreateRequestDTO);
	
	public BankDetailsResponseDTO getEventCreatorBankDetails(Long eventCreatorId);
	
	public void updateBankDetails(Long eventCreatorId,BankDetailsCreateRequestDTO bankDetailsCreateRequestDTO);
	
	
}
