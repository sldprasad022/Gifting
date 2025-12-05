package com.techpixe.dto;

import com.techpixe.enums.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdminSignupDTO 
{
	private String userName;
	
	private String email;
	
	private String password;
	
	private Role role;
}
