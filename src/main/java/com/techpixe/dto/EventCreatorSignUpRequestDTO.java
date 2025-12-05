package com.techpixe.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventCreatorSignUpRequestDTO 
{
	@NotBlank(message = "Mobile number is required")
	private String mobileNumber;
	
	@NotBlank(message = "Password is required")
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*\\d).{8,}$",message = "Password must be at least 8 characters, include 1 uppercase letter and 1 digit")
	private String password;
	
	private String confirmPassword;
}
