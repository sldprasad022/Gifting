package com.techpixe.service;

import org.springframework.data.domain.Page;

import com.techpixe.dto.ChangePasswordRequestDTO;
import com.techpixe.dto.EmailRequestDTO;
import com.techpixe.dto.EmailVerifyRequestDTO;
import com.techpixe.dto.EventCreatorListResponse;
import com.techpixe.dto.EventCreatorLoginResponseDTO;
import com.techpixe.dto.EventCreatorResponseDTO;
import com.techpixe.dto.EventCreatorSignUpRequestDTO;
import com.techpixe.dto.EventCreatorsCountDTO;
import com.techpixe.dto.ForgotPasswordDTO;
import com.techpixe.dto.LoginRequestDto;
import com.techpixe.dto.LoginResponseDTO;
import com.techpixe.dto.MobileNumberRequestDTO;
import com.techpixe.dto.MoblieNumberVerifyRequestDTO;

import jakarta.servlet.http.HttpServletRequest;

public interface EventCreatorService 
{

	
	public LoginResponseDTO login2(LoginRequestDto loginRequestDto, HttpServletRequest httpServletRequest);
	
	
	
	public void changePassword(Long id,ChangePasswordRequestDTO changePasswordRequestDTO);
	
	//Admin-dashboard
	public String toggleEventCreatorStatus(Long eventCreatorId);
	
	public Page<EventCreatorResponseDTO> totalEventCreators(int page, int size);
	
	public Page<EventCreatorResponseDTO> activeEventCreators(int page, int size,boolean active);
	
	public EventCreatorsCountDTO getEventCreatorsSummary();
	
	public Page<EventCreatorListResponse> totalEventCreatorsList(int page, int size);

	
	//---------------------------------------------------
	public void sendRegistrationOTP(MobileNumberRequestDTO mobileNumberRequestDTO) throws Exception;
	
	public void verifyRegistrationOTP(MoblieNumberVerifyRequestDTO moblieNumberVerifyRequestDTO);
	
	void resendRegistrationOTP(MobileNumberRequestDTO mobileNumberRequestDTO);
	
	public void registerEventCreator(EventCreatorSignUpRequestDTO eventCreatorSignUpRequestDTO);
	
	void sendLoginOTP(MobileNumberRequestDTO mobileNumberRequestDTO) throws Exception;
	
	EventCreatorLoginResponseDTO verifyLoginOTP(MoblieNumberVerifyRequestDTO dto);
	
	void resendLoginOTP(MobileNumberRequestDTO mobileNumberRequestDTO);
	
	

	
	
	
	
	
	
	
	
	//---------------------------------------------------
//	public void addEventCreator(EventCreatorSignUpRequestDTO eventCreatorSignUpRequestDTO);
	
//	public void verifyEmail(EmailRequestDTO emailRequestDTO);
	
//	public void verifyEmailOTP(EmailVerifyRequestDTO emailVerifyRequestDTO);
	
//	void resendEmailOTP(EmailRequestDTO emailRequestDTO);   // ✅ new method
	
//	public LoginResponseDTO login(LoginRequestDto loginRequestDto);
	
	//public void forgotPasswordSendOTP(String email);
	
	//public void forgotPasswordVerifyOTP(ForgotPasswordDTO forgotPasswordDTO);
	
}
