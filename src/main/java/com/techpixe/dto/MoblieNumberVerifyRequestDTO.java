package com.techpixe.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoblieNumberVerifyRequestDTO 
{
	 private String mobileNumber;
	 
	 private String otp;
}
