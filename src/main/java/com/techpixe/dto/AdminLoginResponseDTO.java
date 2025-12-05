package com.techpixe.dto;

import com.techpixe.entity.Admin;
import com.techpixe.enums.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdminLoginResponseDTO 
{
	private Long id;
	
	private String userName;
	
	private String email;
	
	private Role role;
	
	public static AdminLoginResponseDTO fromEntity(Admin admin)
	{
		return new AdminLoginResponseDTO(admin.getId(),admin.getUserName(),admin.getEmail(),admin.getRole());
	}
}
