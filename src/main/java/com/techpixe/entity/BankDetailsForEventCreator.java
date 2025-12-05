package com.techpixe.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class BankDetailsForEventCreator 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String bankName;
	
	private Long bankAccountNumber;
	
	private String ifscCode;
	
	private String customerName;
	
	private String branch;
	
	private LocalDateTime createdAt;
	
	private LocalDateTime updatedAt;
	
	private boolean isBankAccountVerify;
	
	@OneToOne
    @JoinColumn(name = "event_creator_id", referencedColumnName = "eventCreatorId", unique = true)
	private EventCreater eventCreater;
	
}
