package com.techpixe.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.techpixe.dto.AdminLoginResponseDTO;
import com.techpixe.dto.AdminSignupDTO;
import com.techpixe.dto.ApiResponse;
import com.techpixe.dto.EmailRequestDTO;
import com.techpixe.dto.EmailVerifyRequestDTO;
import com.techpixe.dto.EventCreatorLoginResponseDTO;
import com.techpixe.dto.EventCreatorSignUpRequestDTO;
import com.techpixe.dto.ForgotPasswordDTO;
import com.techpixe.dto.LoginRequestDto;
import com.techpixe.dto.LoginResponseDTO;
import com.techpixe.dto.MobileNumberRequestDTO;
import com.techpixe.dto.MoblieNumberVerifyRequestDTO;
import com.techpixe.service.AdminService;
import com.techpixe.service.EventCreatorService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController 
{
	@Autowired
	private EventCreatorService eventCreatorService;
	
	@Autowired
	private AdminService adminService;
	
	@PostMapping("/event-creator/auth/mobile/otp/send")
	@Operation(summary = "Send OTP to moblie number for registration",description = "Generates an OTP and sends it to the `user what's app moblie number` for registration. The `mobile number` must be `unique` and `not already verified`.")
	public ResponseEntity<ApiResponse<Void>> sendRegistrationOTP(@Valid @RequestBody MobileNumberRequestDTO mobileNumberRequestDTO) throws Exception
	{
		eventCreatorService.sendRegistrationOTP(mobileNumberRequestDTO);
		return ResponseEntity.ok(ApiResponse.success(200, "OTP Send to what's app number Successfully", null));
	}
	
	@PostMapping("/event-creator/auth/mobile/otp/verify")
	@Operation(summary = "Verify OTP for registration",description = "Verify the `OTP` entered by the user to `confirm` the `moblie number`.")
	public ResponseEntity<ApiResponse<Void>> verifyRegistrationOTP(@RequestBody MoblieNumberVerifyRequestDTO moblieNumberVerifyRequestDTO)
	{
		eventCreatorService.verifyRegistrationOTP(moblieNumberVerifyRequestDTO);
		return ResponseEntity.ok(ApiResponse.success(200, "OTP verified successfully", null));
	}
	
	@PostMapping("/event-creator/auth/mobile/otp/resend")
	@Operation(summary = "Resend OTP to moblie number for registration",description = "`Resend OTP` to the user what's app moblie number for `Registration` if the previous `OTP has expired` or the user requests it again.")
	public ResponseEntity<ApiResponse<Void>> resendRegistrationOTP(@Valid @RequestBody MobileNumberRequestDTO mobileNumberRequestDTO) 
	{
	    eventCreatorService.resendRegistrationOTP(mobileNumberRequestDTO);
	    return ResponseEntity.ok(ApiResponse.success(200, "OTP resent successfully to your mobile number", null));
	}
	
	@PostMapping("/event-creator/register")
	@Operation(summary = "Event creator registration",description = "`Event creator registration`")
	public ResponseEntity<ApiResponse<Void>> registerEventCreator(@Valid @RequestBody EventCreatorSignUpRequestDTO eventCreatorSignUpRequestDTO)
	{
		eventCreatorService.registerEventCreator(eventCreatorSignUpRequestDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(HttpStatus.CREATED.value(), "Event Creator created successfully", null));
	}
	
	@PostMapping("/event-creator/auth/mobile/login/otp/send")
	@Operation(summary = "Send OTP to moblie number for Login",description = "Generates an `OTP` and sends it to the `user's whats'app number` for `login`.")
	public ResponseEntity<ApiResponse<Void>> sendLoginOTP(@Valid @RequestBody MobileNumberRequestDTO mobileNumberRequestDTO) throws Exception
	{
		eventCreatorService.sendLoginOTP(mobileNumberRequestDTO);
		return ResponseEntity.ok(ApiResponse.success(200, "OTP Send to mobile number  successfully", null));
	}
	
	@PostMapping("/event-creator/auth/mobile/login/otp/verify")
	@Operation(summary = "Verify OTP for login",description = "Verify `OTP` for `Login`.")
	public ResponseEntity<ApiResponse<EventCreatorLoginResponseDTO>> verifyLoginOTP(@RequestBody MoblieNumberVerifyRequestDTO moblieNumberVerifyRequestDTO)
	{
		EventCreatorLoginResponseDTO result = eventCreatorService.verifyLoginOTP(moblieNumberVerifyRequestDTO);
		return ResponseEntity.ok(ApiResponse.success(200, "OTP verified successfully and Login successfully", result));
	}
	
	@PostMapping("/event-creator/auth/mobile/login/otp/resend")
	@Operation(summary = "Resend OTP for login",description = "`Resend OTP` for `Login`.")
	public ResponseEntity<ApiResponse<Void>> resendLoginOTP(@Valid @RequestBody MobileNumberRequestDTO mobileNumberRequestDTO)
	{
		eventCreatorService.resendLoginOTP(mobileNumberRequestDTO);
		return ResponseEntity.ok(ApiResponse.success(200, "OTP send to mobile number successfully", null));
	}
	
	
	@PostMapping("/admin-login")
	@Operation(summary = "Email based Login for Admin",description = "`Email` based `Login` for `Admin`")
	public ResponseEntity<ApiResponse<LoginResponseDTO>> loginForAdmin(@RequestBody LoginRequestDto loginRequestDto)
	{
		LoginResponseDTO result = adminService.login(loginRequestDto);
		return ResponseEntity.ok(ApiResponse.success(201, "Login is successfull", result));
	}
	
	
	@PostMapping("/admin/forgot-password/otp/send")
	@Operation(summary = "Send OTP for forgot password",description = "Send an `OTP` to `registered email` to initiate the `password reset` process.")
	public ResponseEntity<ApiResponse<Void>> forgotPasswordSendOTP(@RequestParam String email)
	{
		adminService.forgotPasswordSendOTP(email);
		return ResponseEntity.ok(ApiResponse.success(200, "OTP sent to Email successfully", null));
	}
	
	@PostMapping("/admin/forgot-password/otp/verify")
	@Operation(summary = "Verify OTP and reset password",description = "Verify the `OTP` sent for `password reset` and updates the password if `OTP is valid`.")
	public ResponseEntity<ApiResponse<Void>> forgotPasswordVerifyOTP(@Valid @RequestBody ForgotPasswordDTO forgotPasswordDTO)
	{
		adminService.forgotPasswordVerifyOTP(forgotPasswordDTO);
		return ResponseEntity.ok(ApiResponse.success(200, "Password changed successfully", null));
	}
	

	@PostMapping("/register-admin")
	public ResponseEntity<ApiResponse<Void>> registerAdmin(@RequestBody AdminSignupDTO adminSignupDTO)
	{
		adminService.registerAdmin(adminSignupDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(201, "Created successfully", null));
	}

	
	
	
	
	
	
	
	
	
	//--------------------------------------------------------------------------------------------------------------------------------------------
//	@PostMapping("/verify-email")
//	@Operation(summary = "Send OTP to email",description = "Generates an OTP and sends it to the user's email for verification. The email must be unique and not already verified.")
//	public ResponseEntity<ApiResponse<Void>> verifyEmail(@Valid @RequestBody EmailRequestDTO emailRequestDTO)
//	{
//		eventCreatorService.verifyEmail(emailRequestDTO);
//		return ResponseEntity.ok(ApiResponse.success(200, "OTP Send to Email Successfully", null));
//	}
//	
//	@PostMapping("/resend-email-otp")
//	@Operation(summary = "Resend OTP to email",description = "Resends the OTP to the user's email if the previous OTP has expired or the user requests it again.")
//	public ResponseEntity<ApiResponse<Void>> resendEmailOTP(@Valid @RequestBody EmailRequestDTO emailRequestDTO) 
//	{
//	    eventCreatorService.resendEmailOTP(emailRequestDTO);
//	    return ResponseEntity.ok(ApiResponse.success(200, "OTP resent successfully to your email", null));
//	}
//	
//	@PostMapping("/verify-email-otp")
//	@Operation(summary = "Verify email OTP",description = "Verifies the OTP entered by the user to confirm their email address.")
//	public ResponseEntity<ApiResponse<Void>> verifyEmailOTP(@RequestBody EmailVerifyRequestDTO emailVerifyRequestDTO)
//	{
//		eventCreatorService.verifyEmailOTP(emailVerifyRequestDTO);
//		return ResponseEntity.ok(ApiResponse.success(200, "OTP verified successfully", null));
//	}
//	
//	@PostMapping("/add-event-creator")
//	@Operation(summary = "Create new Event Creator",description = "Registers a new Event Creator. The user's email must be verified before creating the account.")
//	public ResponseEntity<ApiResponse<Void>> addEventCreator(@Valid @RequestBody EventCreatorSignUpRequestDTO eventCreatorSignUpRequestDTO)
//	{
//		eventCreatorService.addEventCreator(eventCreatorSignUpRequestDTO);
//		return ResponseEntity.ok(ApiResponse.success(HttpStatus.CREATED.value(), "EventCreator created successfully", null));
//	}
//	
//	@PostMapping("/login")
//	@Operation(summary = "Event Creator or Admin login",description = "Authenticates an Event Creator or Admin with `email` and `password`")
//	public ResponseEntity<ApiResponse<LoginResponseDTO>> login(@RequestBody LoginRequestDto loginRequestDto)
//	{
//		LoginResponseDTO result = eventCreatorService.login(loginRequestDto);
//		return ResponseEntity.ok(ApiResponse.success(200, "Login is successfull", result));
//	}
	
//	@PostMapping("/forgot-password-send-otp")
//	@Operation(summary = "Send OTP for forgot password",description = "Sends an OTP to the user's registered email to initiate the password reset process.")
//	public ResponseEntity<ApiResponse<Void>> forgotPasswordSendOTP(@RequestParam String email)
//	{
//		eventCreatorService.forgotPasswordSendOTP(email);
//		return ResponseEntity.ok(ApiResponse.success(200, "OTP sent to Email successfully", null));
//	}
//	
//	@PostMapping("/forgot-password/verify-otp")
//	@Operation(summary = "Verify OTP and reset password",description = "Verifies the OTP sent for password reset and updates the user's password if OTP is valid.")
//	public ResponseEntity<ApiResponse<Void>> forgotPasswordVerifyOTP(@Valid @RequestBody ForgotPasswordDTO forgotPasswordDTO)
//	{
//		eventCreatorService.forgotPasswordVerifyOTP(forgotPasswordDTO);
//		return ResponseEntity.ok(ApiResponse.success(200, "Password changed successfully", null));
//	}
	
	
}
