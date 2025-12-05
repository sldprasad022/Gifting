package com.techpixe.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MobileNumberRequestDTO 
{
	@NotBlank(message = "mobile number is required")
    private String mobileNumber;
}
