package com.techpixe.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FeedBackRequestDTO 
{
	@NotBlank(message = "Full Name is required")
    @Size(min = 3, message = "Full Name must be minimum 3 characters")
    @Pattern(regexp = "^[A-Za-z ]+$", message = "Full Name should contain alphabets only")
	private String fullName;
	
	@Email(message = "Email should be valid")
	@NotBlank(message = "Email is required")
	private String email;
	
	@NotBlank(message = "Message is required")
    @Size(min = 10, max = 1000, message = "Message must be between 10 and 1000 characters")
	private String message;
}
