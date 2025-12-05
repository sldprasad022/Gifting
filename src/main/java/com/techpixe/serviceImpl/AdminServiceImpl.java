package com.techpixe.serviceImpl;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.techpixe.dto.AdminLoginResponseDTO;
import com.techpixe.dto.AdminSignupDTO;
import com.techpixe.dto.ForgotPasswordDTO;
import com.techpixe.dto.LoginRequestDto;
import com.techpixe.dto.LoginResponseDTO;
import com.techpixe.entity.Admin;
import com.techpixe.entity.EventCreater;
import com.techpixe.enums.Role;
import com.techpixe.exception.NoOtpRequestFoundException;
import com.techpixe.exception.OTPMismatchException;
import com.techpixe.exception.OtpExpiredException;
import com.techpixe.exception.PasswordMismatchException;
import com.techpixe.exception.UserNotFoundException;
import com.techpixe.repository.AdminRepository;
import com.techpixe.service.AdminService;
import com.techpixe.util.JwtUtils;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class AdminServiceImpl implements AdminService
{
	@Autowired
	private AdminRepository adminRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private JwtUtils jwtUtils;
	
	@Autowired
	private JavaMailSender javaMailSender;
	
	@Value("${spring.mail.username}")
	private String fromMail;
	
	private static final int OTP_VALIDITY_MINUTES = 5;

	@Override
	public LoginResponseDTO login(LoginRequestDto loginRequestDto) 
	{
		Admin admin = adminRepository.findByEmail(loginRequestDto.getEmail()).orElseThrow(()-> new UserNotFoundException("User is not found"));
		
		if(!passwordEncoder.matches(loginRequestDto.getPassword(),admin.getPassword())) 
		{
			throw new PasswordMismatchException("Password does not match");
		}
		
		String token = jwtUtils.generateToken(loginRequestDto.getEmail(), admin.getRole().name());
		AdminLoginResponseDTO adminLoginResponseDTO = AdminLoginResponseDTO.fromEntity(admin);
		
		return new LoginResponseDTO(token,adminLoginResponseDTO);
	}

	public static String generateOTP()
	{
		Random random = new Random();
		int otp = 100000 + random.nextInt(900000); // Generates a random number between 100000 and 999999
		return String.valueOf(otp);
	}
	

	@Override
	public void forgotPasswordSendOTP(String email) 
	{
		Admin admin = adminRepository.findByEmail(email).orElseThrow(()-> new UserNotFoundException("User with email "+email+" not found"));
		String generatedOTP = generateOTP();
		admin.setOtp(passwordEncoder.encode(generatedOTP));
		admin.setOtpExpiry(LocalDateTime.now().plusMinutes(OTP_VALIDITY_MINUTES));
		adminRepository.save(admin);
		
		try
	    {
	        MimeMessage message = javaMailSender.createMimeMessage();
	        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

	        helper.setFrom(fromMail);
	        helper.setTo(email);
	        helper.setSubject("OTP for Forgot Password - Gifting Application");

	        String emailBody = String.format(
	                "<!DOCTYPE html>" +
	                        "<html lang=\"en\">" +
	                        "<head>" +
	                        "   <meta charset=\"UTF-8\">" +
	                        "   <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">" +
	                        "   <style>" +
	                        "       body { font-family: Arial, sans-serif; background-color: #f4f4f4; margin: 0; padding: 0; }" +
	                        "       .container { padding: 20px; background-color: #ffffff; max-width: 600px; margin: auto; border: 1px solid #e0e0e0; border-radius: 8px; }" +
	                        "       .header { background-color: #4CAF50; padding: 20px; border-top-left-radius: 8px; border-top-right-radius: 8px; color: #ffffff; text-align: center; }" +
	                        "       .header h1 { margin: 0; font-size: 24px; }" +
	                        "       .content { padding: 20px; color: #333333; }" +
	                        "       .content p { line-height: 1.6; font-size: 16px; }" +
	                        "       .otp { font-size: 24px; font-weight: bold; color: #ff5722; background-color: #fff3e0; padding: 10px; text-align: center; border-radius: 5px; margin: 15px 0; }" +
	                        "       .footer { background-color: #4CAF50; padding: 15px; text-align: center; color: #ffffff; border-bottom-left-radius: 8px; border-bottom-right-radius: 8px; font-size: 14px; }" +
	                        "       .support { background-color: #e0f7fa; padding: 10px; margin: 20px 0; border-radius: 5px; text-align: center; }" +
	                        "       a { color: #00796b; text-decoration: none; }" +
	                        "   </style>" +
	                        "</head>" +
	                        "<body>" +
	                        "   <div class=\"container\">" +
	                        "       <div class=\"header\">" +
	                        "           <h1>Gifting Application - Forgot Password</h1>" +
	                        "       </div>" +
	                        "       <div class=\"content\">" +
	                        "           <p>Dear %s,</p>" +
	                        "           <p>We received a request to reset the password for your account associated with this email address  (<strong>%s</strong>).</p>" +
	                        "           <p>Please use the following One-Time Password (OTP) to reset your password:</p>" +
	                        "           <div class=\"otp\">%s</div>" +
	                        "           <p>If you did not request this, please ignore this email or contact our support team.</p>" +
	                        "           <div class=\"support\">" +
	                        "               <p>For assistance, contact us at <a href=\"mailto:support@techpixe.com\">info@techpixe.com</a>.</p>" +
	                        "           </div>" +
	                        "       </div>" +
	                        "       <div class=\"footer\">" +
	                        "           <p>Thank you, <br>The TechPixe Team</p>" +
	                        "           <p>&copy; 2024 TechPixe. All rights reserved.</p>" +
	                        "       </div>" +
	                        "   </div>" +
	                        "</body>" +
	                        "</html>",
	                email,          // Dear %s
	                email,          // email in (<strong>%s</strong>)
	                generatedOTP    // OTP
	        );

	        helper.setText(emailBody, true);
	        javaMailSender.send(message);
	    }
	    catch (MessagingException e)
	    {
	        throw new RuntimeException("Failed to send email", e);
	    }
		
		
	}

	@Override
	public void forgotPasswordVerifyOTP(ForgotPasswordDTO forgotPasswordDTO) 
	{
		Admin admin = adminRepository.findByEmail(forgotPasswordDTO.getEmail()).orElseThrow(()-> new UserNotFoundException("User with email "+forgotPasswordDTO.getEmail()+" not found"));
		if (admin.getOtp()== null || admin.getOtpExpiry()==null) 
		{
			throw new NoOtpRequestFoundException("OTP is not requested or OTP expired");
		}
		if (admin.getOtpExpiry().isBefore(LocalDateTime.now())) 
		{
			throw new OtpExpiredException("OTP Expired");
		}
		if (!passwordEncoder.matches(forgotPasswordDTO.getOtp(), admin.getOtp())) 
		{
			throw new OTPMismatchException("OTP does not match");
		}
		
		admin.setPassword(passwordEncoder.encode(forgotPasswordDTO.getPassword()));
		admin.setOtp(null);
		admin.setOtpExpiry(null);
		adminRepository.save(admin);
	}

	@Override
	public void registerAdmin(AdminSignupDTO adminSignupDTO) 
	{
		Admin admin = new Admin();
		admin.setUserName(adminSignupDTO.getUserName());
		admin.setEmail(adminSignupDTO.getEmail());
		admin.setPassword(passwordEncoder.encode(adminSignupDTO.getPassword()));
		admin.setRole(Role.ROLE_ADMIN);
		adminRepository.save(admin);
		
	}

}
