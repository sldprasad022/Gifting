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
public class Admin 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String userName;
	
	private String email;
	
	private String password;
	
	private String otp;
    
    private LocalDateTime otpExpiry;
    
    private LocalDateTime accountLockedUntil;
    
    private LocalDateTime lastLogin;
	
	@Enumerated(EnumType.STRING)
	private Role role;
	
	private boolean isActive;
}
