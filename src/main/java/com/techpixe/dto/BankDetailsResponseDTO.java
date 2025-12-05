package com.techpixe.dto;

import java.time.LocalDateTime;

import com.techpixe.entity.BankDetailsForEventCreator;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BankDetailsResponseDTO 
{
	private Long id;
	
	private String bankName;
	
	private Long bankAccountNumber;
	
	private String ifscCode;
	
	private String customerName;
	
	private String branch;
	
	private LocalDateTime createdAt;
	
	private LocalDateTime updatedAt;
	
	private boolean isBankAccountVerify;
	
	private Long eventCreatorId;
	
	public static BankDetailsResponseDTO fromEntity(BankDetailsForEventCreator bankDetailsForEventCreator)
	{
		return new BankDetailsResponseDTO(bankDetailsForEventCreator.getId(),bankDetailsForEventCreator.getBankName(),bankDetailsForEventCreator.getBankAccountNumber(),bankDetailsForEventCreator.getIfscCode(), bankDetailsForEventCreator.getCustomerName(),
				bankDetailsForEventCreator.getBranch(),bankDetailsForEventCreator.getCreatedAt(),bankDetailsForEventCreator.getUpdatedAt(),bankDetailsForEventCreator.isBankAccountVerify(),bankDetailsForEventCreator.getEventCreater().getEventCreatorId());
	}
}
