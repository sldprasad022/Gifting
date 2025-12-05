package com.techpixe.serviceImpl;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.techpixe.dto.BankDetailsCreateRequestDTO;
import com.techpixe.dto.BankDetailsResponseDTO;
import com.techpixe.entity.BankDetailsForEventCreator;
import com.techpixe.entity.EventCreater;
import com.techpixe.exception.UserNotFoundException;
import com.techpixe.repository.BankDetailsForEventCreatorRepository;
import com.techpixe.repository.EventCreatorRepository;
import com.techpixe.service.BankDetailsForEventCreatorService;

@Service
public class BankDetailsForEventCreatorServiceImpl implements BankDetailsForEventCreatorService
{
	@Autowired
	private BankDetailsForEventCreatorRepository bankDetailsForEventCreatorRepository;
	
	@Autowired
	private EventCreatorRepository eventCreatorRepository;

	@Override
	public void saveBankDetails(Long eventCreatorId, BankDetailsCreateRequestDTO bankDetailsCreateRequestDTO) 
	{
		EventCreater eventCreater = eventCreatorRepository.findById(eventCreatorId).orElseThrow(()-> new UserNotFoundException("Event creator with "+eventCreatorId+" is not found"));
		
		BankDetailsForEventCreator bankDetailsForEventCreator = new BankDetailsForEventCreator();
		bankDetailsForEventCreator.setBankName(bankDetailsCreateRequestDTO.getBankName());
		bankDetailsForEventCreator.setBankAccountNumber(bankDetailsCreateRequestDTO.getBankAccountNumber());
		bankDetailsForEventCreator.setIfscCode(bankDetailsCreateRequestDTO.getIfscCode());
		bankDetailsForEventCreator.setBranch(bankDetailsCreateRequestDTO.getBranch());
		bankDetailsForEventCreator.setCustomerName(bankDetailsCreateRequestDTO.getCustomerName());
		bankDetailsForEventCreator.setCreatedAt(LocalDateTime.now());
		
		bankDetailsForEventCreator.setEventCreater(eventCreater);
		
		bankDetailsForEventCreatorRepository.save(bankDetailsForEventCreator);
		
	}

	@Override
	public BankDetailsResponseDTO getEventCreatorBankDetails(Long eventCreatorId) 
	{
		BankDetailsForEventCreator bankDetailsForEventCreator = bankDetailsForEventCreatorRepository.findByEventCreaterEventCreatorId(eventCreatorId)
																			.orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"Bank details with "+eventCreatorId+" is not found"));
		BankDetailsResponseDTO data = BankDetailsResponseDTO.fromEntity(bankDetailsForEventCreator);
		return data;
	}

	@Override
    public void updateBankDetails(Long eventCreatorId, BankDetailsCreateRequestDTO dto) 
	{

        // Step-1: Check account verification status
        Boolean isVerified = bankDetailsForEventCreatorRepository.isBankAccountVerified(eventCreatorId);

        if (isVerified != null && isVerified) 
        {
            throw new RuntimeException("Bank account already verified. Update not allowed!");
        }

        // Step-2: Get Bank Details
        BankDetailsForEventCreator bankDetails = bankDetailsForEventCreatorRepository.findByEventCreaterEventCreatorId(eventCreatorId)
                .orElseThrow(() -> new RuntimeException("Bank details not found for event creator"));

        // Step-3: Update fields
        bankDetails.setBankName(dto.getBankName());
        bankDetails.setBankAccountNumber(dto.getBankAccountNumber());
        bankDetails.setIfscCode(dto.getIfscCode());
        bankDetails.setCustomerName(dto.getCustomerName());
        bankDetails.setBranch(dto.getBranch());
        bankDetails.setUpdatedAt(LocalDateTime.now());

        bankDetailsForEventCreatorRepository.save(bankDetails);
    }
	
	
	
	
}
