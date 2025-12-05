package com.techpixe.entity;

import java.time.LocalDateTime;

import com.techpixe.enums.Role;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class EventCreater 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long eventCreatorId;
	
	private String mobileNumber;
	
	private String otp;
	
	private LocalDateTime otpExpiry;
	
	//------------------------------
	
	private int failedLoginAttempts = 0;
    
    private LocalDateTime accountLockedUntil;
    
    private LocalDateTime lastLogin;
	
	//------------------------------
	
    private boolean isMoblieNumberVerified;
	
	private boolean isProfileCompleted;
	
	private String password;
	
	@Enumerated(EnumType.STRING)
	private Role role;
	
	private boolean isActiveEventCreatorStatus;
}
