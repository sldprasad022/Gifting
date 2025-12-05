package com.techpixe.service;

import com.techpixe.dto.AdminSignupDTO;
import com.techpixe.dto.ForgotPasswordDTO;
import com.techpixe.dto.LoginRequestDto;
import com.techpixe.dto.LoginResponseDTO;

public interface AdminService 
{
	public LoginResponseDTO login(LoginRequestDto loginRequestDto);
	
	public void forgotPasswordSendOTP(String email);
	
	public void forgotPasswordVerifyOTP(ForgotPasswordDTO forgotPasswordDTO);
	
	public void registerAdmin(AdminSignupDTO adminSignupDTO);
}
