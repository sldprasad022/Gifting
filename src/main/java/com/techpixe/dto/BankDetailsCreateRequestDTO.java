package com.techpixe.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BankDetailsCreateRequestDTO 
{
	private String bankName;
	
	private Long bankAccountNumber;
	
	private String ifscCode;
	
	private String customerName;
	
	private String branch;
	
}
