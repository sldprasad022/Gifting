package com.techpixe.serviceImpl;

import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.techpixe.dto.ChangePasswordRequestDTO;
import com.techpixe.dto.EventCreatorListResponse;
import com.techpixe.dto.EventCreatorLoginResponseDTO;
import com.techpixe.dto.EventCreatorResponseDTO;
import com.techpixe.dto.EventCreatorSignUpRequestDTO;
import com.techpixe.dto.EventCreatorsCountDTO;
import com.techpixe.dto.LoginRequestDto;
import com.techpixe.dto.LoginResponseDTO;
import com.techpixe.dto.MobileNumberRequestDTO;
import com.techpixe.dto.MoblieNumberVerifyRequestDTO;
import com.techpixe.entity.EventCreater;
import com.techpixe.entity.Wallet;
import com.techpixe.enums.Role;
import com.techpixe.exception.IncorrectOldPasswordException;
import com.techpixe.exception.MobileNumberAlreadyExistsException;
import com.techpixe.exception.MobileNumberNotVerifiedException;
import com.techpixe.exception.NoOtpRequestFoundException;
import com.techpixe.exception.OTPMismatchException;
import com.techpixe.exception.OtpExpiredException;
import com.techpixe.exception.PasswordMismatchException;
import com.techpixe.exception.UserNotFoundException;
import com.techpixe.repository.EventCreatorRepository;
import com.techpixe.repository.PaymentRepository;
import com.techpixe.repository.WalletRepository;
import com.techpixe.service.EventCreatorService;
import com.techpixe.util.JwtUtils;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class EventCreatorServiceImpl implements EventCreatorService
{
	@Autowired
	private EventCreatorRepository eventCreatorRepository;
	
	@Autowired
	private WalletRepository walletRepository;
	
	@Autowired
	private PaymentRepository paymentRepository;

	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private JwtUtils jwtUtils;
	
	@Autowired
	private JavaMailSender javaMailSender;
	
	@Value("${spring.mail.username}")
	private String fromMail;
	
	private static final int OTP_VALIDITY_MINUTES = 5;
	
	
	public static String generateOTP()
	{
		Random random = new Random();
		int otp = 100000 + random.nextInt(900000); // Generates a random number between 100000 and 999999
		return String.valueOf(otp);
	}
	
	
	@Override
	public void sendRegistrationOTP(MobileNumberRequestDTO mobileNumberRequestDTO) throws Exception 
	{
	    String mobileNumber = mobileNumberRequestDTO.getMobileNumber();

	    
	    Optional<EventCreater> existing = eventCreatorRepository.findByMobileNumber(mobileNumber);

	    if (existing.isPresent() && existing.get().isMoblieNumberVerified()) 
	    {
	        throw new MobileNumberAlreadyExistsException("Mobile already verified. Please login.");
	    }
	    
	    System.err.println(mobileNumberRequestDTO);
	    EventCreater eventCreater = new EventCreater();
	    eventCreater.setMobileNumber(mobileNumber); // Save as mobile
	    String generatedOTP = generateOTP();
	    eventCreater.setOtp(passwordEncoder.encode(generatedOTP));
	    System.out.println(generatedOTP);
	    eventCreater.setOtpExpiry(LocalDateTime.now().plusMinutes(OTP_VALIDITY_MINUTES));
	    eventCreatorRepository.save(eventCreater);
	    sendWhatsappOTP(mobileNumber, generatedOTP); // Pass mobile, not email
	}
	
	@Override
	public void verifyRegistrationOTP(MoblieNumberVerifyRequestDTO dto) 
	{
		System.err.println(dto);
		
	    EventCreater eventCreater = eventCreatorRepository.findByMobileNumber(dto.getMobileNumber())
	            												.orElseThrow(() ->new UserNotFoundException("User with mobile " + dto.getMobileNumber() + " not found"));
	    System.err.println(eventCreater);
	    
	    if (eventCreater.getOtp() == null || eventCreater.getOtpExpiry() == null) 
	    {
	        throw new NoOtpRequestFoundException("No OTP request found. Please request a new OTP.");
	    }

	    if (eventCreater.getOtpExpiry().isBefore(LocalDateTime.now()))
	    {
	        throw new OtpExpiredException("OTP expired. Request a new one.");
	    }

	    if (!passwordEncoder.matches(dto.getOtp(), eventCreater.getOtp()))
	    {
	        throw new OTPMismatchException("Invalid OTP. Try again.");
	    }

	
	    eventCreater.setMoblieNumberVerified(true);	    
	    eventCreater.setOtp(null);
	    eventCreater.setOtpExpiry(null);
	    eventCreatorRepository.save(eventCreater);
	  
	}
	
	@Override
	public void resendRegistrationOTP(MobileNumberRequestDTO mobileNumberRequestDTO) 
	{
	    String mobile = mobileNumberRequestDTO.getMobileNumber();

	    EventCreater eventCreater = eventCreatorRepository.findByMobileNumber(mobile)
	            						.orElseThrow(() -> new UserNotFoundException("No user found with this mobile. Register first."));

	    if (eventCreater.isMoblieNumberVerified())
	    {
	        throw new MobileNumberAlreadyExistsException("Mobile already verified. Please login.");
	    }
	    
	    
	    String newOtp = generateOTP();
	    eventCreater.setOtp(passwordEncoder.encode(newOtp));
	    eventCreater.setOtpExpiry(LocalDateTime.now().plusMinutes(OTP_VALIDITY_MINUTES));
	    eventCreatorRepository.save(eventCreater);

	    // *** SEND WHATSAPP OTP ***
	    sendWhatsappOTP(mobile, newOtp);
	}
	
	@Override
	public void registerEventCreator(EventCreatorSignUpRequestDTO eventCreatorSignUpRequestDTO) 
	{
		EventCreater eventCreater = eventCreatorRepository.findByMobileNumber(eventCreatorSignUpRequestDTO.getMobileNumber())
							.orElseThrow(()-> new UserNotFoundException("User with the mobile number "+eventCreatorSignUpRequestDTO.getMobileNumber()+" is not found"));
		
		if (!eventCreater.isMoblieNumberVerified()) 
		{
			throw new MobileNumberNotVerifiedException("Mobile Number is not verified yet");
		}
		
		if (!eventCreatorSignUpRequestDTO.getPassword().equals(eventCreatorSignUpRequestDTO.getConfirmPassword())) 
		{
			throw new PasswordMismatchException("Password and Confirm Password doesn't match");
		}
		
		eventCreater.setMobileNumber(eventCreatorSignUpRequestDTO.getMobileNumber());
		eventCreater.setPassword(passwordEncoder.encode(eventCreatorSignUpRequestDTO.getPassword()));
		eventCreater.setRole(Role.ROLE_EVENTCREATOR);
		eventCreater.setProfileCompleted(true);
		eventCreater.setActiveEventCreatorStatus(true);
		
		EventCreater savedEventCreator = eventCreatorRepository.save(eventCreater);
		
		// ------------------------------------------------------
//	    // CREATE WALLET ONLY ONCE FOR THIS EVENT CREATOR
//	    // ------------------------------------------------------
	    boolean walletExists = walletRepository.existsByEventCreator(savedEventCreator);

	    if (!walletExists) 
	    {
	        Wallet wallet = new Wallet();
	        wallet.setEventCreator(savedEventCreator);
	        wallet.setEventCreatorWalletBalanceAmount(BigDecimal.ZERO); // initial balance

	        walletRepository.save(wallet);
	    }
			
	}
	
	@Override
	public void sendLoginOTP(MobileNumberRequestDTO mobileNumberRequestDTO) throws Exception 
	{
	    String mobileNumber = mobileNumberRequestDTO.getMobileNumber();  
	    Optional<EventCreater> existing = eventCreatorRepository.findByMobileNumber(mobileNumber);
	    if (existing.isPresent()) 
	    { 
		    String generatedOTP = generateOTP();
		    existing.get().setOtp(passwordEncoder.encode(generatedOTP));
		    System.out.println(generatedOTP);
		    existing.get().setOtpExpiry(LocalDateTime.now().plusMinutes(OTP_VALIDITY_MINUTES));
		    eventCreatorRepository.save(existing.get());
		    System.out.println("262" + generatedOTP);
		    sendWhatsappOTP(mobileNumber, generatedOTP); // Pass mobile, not email
	    }
	    else 
	    {
			throw new UserNotFoundException("User is not found");
	    }
	    
	}
	
	
	
	@Override
	public EventCreatorLoginResponseDTO verifyLoginOTP(MoblieNumberVerifyRequestDTO dto) 
	{
		System.err.println(dto);
		
	    EventCreater eventCreater = eventCreatorRepository.findByMobileNumber(dto.getMobileNumber()).orElseThrow(() ->new UserNotFoundException("User with mobile " + dto.getMobileNumber() + " not found"));
	    
	    System.err.println(eventCreater);
	    
	    if (eventCreater.getOtp() == null || eventCreater.getOtpExpiry() == null)
	    {
	        throw new NoOtpRequestFoundException("No OTP request found. Please request a new OTP.");
	    }

	    if (eventCreater.getOtpExpiry().isBefore(LocalDateTime.now()))
	    {
	        throw new OtpExpiredException("OTP expired. Request a new one.");
	    }

	    if (!passwordEncoder.matches(dto.getOtp(), eventCreater.getOtp())) 
	    {
	        throw new OTPMismatchException("Invalid OTP. Try again.");
	    }

	
	    eventCreater.setMoblieNumberVerified(true);	    
	    eventCreater.setOtp(null);
	    eventCreater.setOtpExpiry(null);
	    eventCreatorRepository.save(eventCreater);
	    
		String token = jwtUtils.generateToken(dto.getMobileNumber(), eventCreater.getRole().name());
		EventCreatorResponseDTO eventCreatorResponseDTO = EventCreatorResponseDTO.fromEntity(eventCreater);
		
		return new EventCreatorLoginResponseDTO(token,eventCreatorResponseDTO);
	}
	
	
	
	@Override
	public void resendLoginOTP(MobileNumberRequestDTO mobileNumberRequestDTO)
	{
		EventCreater eventCreater = eventCreatorRepository.findByMobileNumber(mobileNumberRequestDTO.getMobileNumber())
				.orElseThrow(()-> new UserNotFoundException("User with mobile number "+mobileNumberRequestDTO.getMobileNumber()+" is not found"));
		
		if (!eventCreater.isMoblieNumberVerified()) 
		{
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Please Register First");
		}
		
		String generatedOTP = generateOTP();
		eventCreater.setOtp(passwordEncoder.encode(generatedOTP));
		eventCreater.setOtpExpiry(LocalDateTime.now().plusMinutes(OTP_VALIDITY_MINUTES));
		eventCreatorRepository.save(eventCreater);
		
		sendWhatsappOTP(mobileNumberRequestDTO.getMobileNumber(),generatedOTP);
		
		
	}


	
	private void sendWhatsappOTP(String mobileNumber, String otp) 
	{
	    String url = "https://bharataibot.com/api/3ea3bd15-0348-4c60-bba2-23bb66786a27/contact/send-template-message";

	    String jsonPayload = """
	        {
	          "from_phone_number_id": "623982857456212",
	          "phone_number": "%s",
	          "template_name": "otp",
	          "template_language": "en_US",
	          "field_1": "%s",
	          "field_2": "User",
	          "button_0": "10",
	          "contact": {
	            "first_name": "User",
	            "country": "india",
	            "language_code": "en",
	            "groups": "examplegroup1"
	          }
	        }
	        """.formatted(mobileNumber, otp);

	    HttpClient client = HttpClient.newHttpClient();
	    HttpRequest request = HttpRequest.newBuilder()
	            .uri(URI.create(url))
	            .header("Content-Type", "application/json")
	            .header("Authorization", "Bearer 10kVx2vBHp5exIvLUYYEwoVdoN00uR5tBCURx11p8wSDMJwkCf8QLVJaNpLwgGUj")
	         //   .header("Cookie", "PHPSESSID=tgh1ovhffldp55jg7ql9up2dor") // Include if needed
	            .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
	            .build();

	    try 
	    {
	        HttpResponse<String> resp = client.send(request, HttpResponse.BodyHandlers.ofString());
	        System.out.println("WhatsApp (bharataibot) status: " + resp.statusCode());
	        System.out.println("Response body: " + resp.body());

	        if (resp.statusCode() >= 400) 
	        {
	            throw new RuntimeException("bharataibot API error: " + resp.body());
	        }
	    } 
	    catch (Exception e) 
	    {
	        throw new RuntimeException("Failed to call bharataibot", e);
	    }
	}
	







	@Override
	public void changePassword(Long id,ChangePasswordRequestDTO changePasswordRequestDTO) 
	{
		EventCreater eventCreater = eventCreatorRepository.findById(id).orElseThrow(()-> new UserNotFoundException("User not found"));
		if (!passwordEncoder.matches(changePasswordRequestDTO.getOldPassword(), eventCreater.getPassword())) 
		{
			throw new IncorrectOldPasswordException("Old password wrong");
		}
		if (!changePasswordRequestDTO.getNewPassword().equals(changePasswordRequestDTO.getConfirmPassword())) 
		{
			throw new PasswordMismatchException("Password and confirm password do not match");
		}
		eventCreater.setPassword(passwordEncoder.encode(changePasswordRequestDTO.getConfirmPassword()));
		eventCreatorRepository.save(eventCreater);
		
	}

	@Override
	public String toggleEventCreatorStatus(Long eventCreatorId) 
	{
		EventCreater eventCreater = eventCreatorRepository.findById(eventCreatorId).orElseThrow(()-> new UserNotFoundException("User not found"));
		eventCreater.setActiveEventCreatorStatus(!eventCreater.isActiveEventCreatorStatus());
		eventCreatorRepository.save(eventCreater);
		
		if (eventCreater.isActiveEventCreatorStatus()) 
		{
			return "Event Creator activated successfully";
		}
		else
		{
			return "Event creator deactivated successfully";
		}
	}
	
	@Override
	public Page<EventCreatorResponseDTO> totalEventCreators(int page, int size) 
	{
		Pageable pageable = PageRequest.of(page, size,Sort.by("eventCreatorId").ascending());
		Page<EventCreater> response = eventCreatorRepository.findAll(pageable);
		Page<EventCreatorResponseDTO> result = EventCreatorResponseDTO.fromEntityPage(response);
		return result;
	}
	

	@Override
	public Page<EventCreatorResponseDTO> activeEventCreators(int page, int size,boolean active) 
	{
		Pageable pageable = PageRequest.of(page, size,Sort.by("eventCreatorId").ascending());
		Page<EventCreater> response = eventCreatorRepository.findByIsActiveEventCreatorStatus(active, pageable);
		Page<EventCreatorResponseDTO> result = EventCreatorResponseDTO.fromEntityPage(response);
		return result;
	}

	@Override
	public EventCreatorsCountDTO getEventCreatorsSummary() 
	{
		EventCreatorsCountDTO eventCreatorsCountDTO = new EventCreatorsCountDTO();
		eventCreatorsCountDTO.setTotalEventCreatorsCount(eventCreatorRepository.countByRole(Role.ROLE_EVENTCREATOR));
		eventCreatorsCountDTO.setTotalActiveEventCreatorsCount(eventCreatorRepository.countByRoleAndIsActiveEventCreatorStatusTrue(Role.ROLE_EVENTCREATOR));
		eventCreatorsCountDTO.setTotalInActiveEventCreatorsCount(eventCreatorRepository.countByRoleAndIsActiveEventCreatorStatusFalse(Role.ROLE_EVENTCREATOR));
		
		return eventCreatorsCountDTO;
	}
	
	
 	@Override
	public Page<EventCreatorListResponse> totalEventCreatorsList(int page, int size) 
 	{

	    Pageable pageable = PageRequest.of(page, size, Sort.by("eventCreatorId").ascending());
	    Page<EventCreater> response = eventCreatorRepository.findAll(pageable);

	    List<EventCreatorListResponse> dtoList = response.getContent()
	            									.stream()
	            									.map(ec -> {
	            									Long revenue = paymentRepository.getTotalAmountByEventCreator(ec.getEventCreatorId());
	            									return EventCreatorListResponse.fromEntity(ec, revenue);
	            									})
	            									.collect(Collectors.toList());

	    return new PageImpl<>(dtoList, pageable, response.getTotalElements());
	}


	@Override
	public LoginResponseDTO login2(LoginRequestDto loginRequestDto, HttpServletRequest httpServletRequest) 
	{
		// TODO Auto-generated method stub
		return null;
	}

	

	

	

	
	
	
	
	
	
	
//--------------------------------------------------------------------------------------------------------------------------------------------
//	@Override
//	public void addEventCreator(EventCreatorSignUpRequestDTO eventCreatorSignUpRequestDTO) 
//	{
//			EventCreater eventCreater = eventCreatorRepository.findByEmail(eventCreatorSignUpRequestDTO.getEmail()).orElseThrow(()-> new UserNotFoundException("User with email "+eventCreatorSignUpRequestDTO.getEmail()+" not found"));
//			
//			
//			
//			if (!eventCreatorSignUpRequestDTO.getPassword().equals(eventCreatorSignUpRequestDTO.getConfirmPassword()))
//			{
//				throw new PasswordMismatchException("password and confirm password do not match");
//			}
//			if (!eventCreater.isEmailVerified()) 
//			{
//				throw new EmailNotVerifiedException("Email is not verified yet");
//			}
//
//			eventCreater.setMobileNumber(eventCreatorSignUpRequestDTO.getMobileNumber());
//			eventCreater.setPassword(passwordEncoder.encode(eventCreatorSignUpRequestDTO.getPassword()));
//			eventCreater.setRole(Role.ROLE_EVENTCREATOR);
//			eventCreater.setProfileCompleted(true);
//			eventCreater.setActiveEventCreatorStatus(true);
//			
//			EventCreater savedEventCreator = eventCreatorRepository.save(eventCreater);
//			
//			// ------------------------------------------------------
//		    // CREATE WALLET ONLY ONCE FOR THIS EVENT CREATOR
//		    // ------------------------------------------------------
//		    boolean walletExists = walletRepository.existsByEventCreator(savedEventCreator);
//
//		    if (!walletExists) 
//		    {
//		        Wallet wallet = new Wallet();
//		        wallet.setEventCreator(savedEventCreator);
//		        wallet.setTotalAmount(0.0); // initial balance
//
//		        walletRepository.save(wallet);
//		    }
//	}
//	
//	public static String generateOTP()
//	{
//		Random random = new Random();
//		int otp = 100000 + random.nextInt(900000); // Generates a random number between 100000 and 999999
//		return String.valueOf(otp);
//	}
//	
//	private void sendVerificationEmail(String email, String otp) 
//	{
//	    try 
//	    {
//	        MimeMessage message = javaMailSender.createMimeMessage();
//	        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
//
//	        helper.setFrom(fromMail);
//	        helper.setTo(email);
//	        helper.setSubject("OTP for Email Verification - Gifting Application");
//
//	        String emailBody = String.format(
//	                "<!DOCTYPE html>" +
//	                        "<html lang=\"en\">" +
//	                        "<head>" +
//	                        "   <meta charset=\"UTF-8\">" +
//	                        "   <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">" +
//	                        "   <style>" +
//	                        "       body { font-family: Arial, sans-serif; background-color: #f4f4f4; margin: 0; padding: 0; }" +
//	                        "       .container { padding: 20px; background-color: #ffffff; max-width: 600px; margin: auto; border: 1px solid #e0e0e0; border-radius: 8px; }" +
//	                        "       .header { background-color: #4CAF50; padding: 20px; border-top-left-radius: 8px; border-top-right-radius: 8px; color: #ffffff; text-align: center; }" +
//	                        "       .header h1 { margin: 0; font-size: 24px; }" +
//	                        "       .content { padding: 20px; color: #333333; }" +
//	                        "       .content p { line-height: 1.6; font-size: 16px; }" +
//	                        "       .otp { font-size: 24px; font-weight: bold; color: #ff5722; background-color: #fff3e0; padding: 10px; text-align: center; border-radius: 5px; margin: 15px 0; }" +
//	                        "       .footer { background-color: #4CAF50; padding: 15px; text-align: center; color: #ffffff; border-bottom-left-radius: 8px; border-bottom-right-radius: 8px; font-size: 14px; }" +
//	                        "       .support { background-color: #e0f7fa; padding: 10px; margin: 20px 0; border-radius: 5px; text-align: center; }" +
//	                        "       a { color: #00796b; text-decoration: none; }" +
//	                        "   </style>" +
//	                        "</head>" +
//	                        "<body>" +
//	                        "   <div class=\"container\">" +
//	                        "       <div class=\"header\">" +
//	                        "           <h1>Gifting Application - Email Verification</h1>" +
//	                        "       </div>" +
//	                        "       <div class=\"content\">" +
//	                        "           <p>Dear %s,</p>" +
//	                        "           <p>We received a request to verify your account associated with this email address (<strong>%s</strong>).</p>" +
//	                        "           <p>To verify your email, please use the following One-Time Password (OTP):</p>" +
//	                        "           <div class=\"otp\">%s</div>" +
//	                        "           <p>If you did not request this, please ignore this email or contact our support team.</p>" +
//	                        "           <div class=\"support\">" +
//	                        "               <p>For assistance, contact us at <a href=\"mailto:support@techpixe.com\">info@techpixe.com</a>.</p>" +
//	                        "           </div>" +
//	                        "       </div>" +
//	                        "       <div class=\"footer\">" +
//	                        "           <p>Thank you,<br>The TechPixe Team</p>" +
//	                        "           <p>&copy; 2025 TechPixe. All rights reserved.</p>" +
//	                        "       </div>" +
//	                        "   </div>" +
//	                        "</body>" +
//	                        "</html>",
//	                email,  // Dear %s
//	                email,  // Email in <strong>%s</strong>
//	                otp     // OTP
//	        );
//
//	        helper.setText(emailBody, true);
//	        javaMailSender.send(message);
//	    }
//	    catch (MessagingException e) 
//	    {
//	        throw new RuntimeException("Failed to send verification email", e);
//	    }
//	}
//
//
//	@Override
//	public void verifyEmail(EmailRequestDTO emailRequestDTO) 
//	{
//	    String email = emailRequestDTO.getEmail();
//	    Optional<EventCreater> existing = eventCreatorRepository.findByEmail(email);
//
//	    if (existing.isPresent() && existing.get().isEmailVerified()) 
//	    {
//	        throw new EmailAlreayExistsException("Email already verified. Please login.");
//	    }
//
//	    if (existing.isPresent())
//	    {
//	        throw new EmailAlreayExistsException("Email already exists. Please use resend OTP.");
//	    }
//
//	    // First-time user
//	    EventCreater eventCreater = new EventCreater();
//	    eventCreater.setEmail(email);
//	    String generatedOTP = generateOTP();
//	    eventCreater.setOtp(passwordEncoder.encode(generatedOTP));
//	    eventCreater.setOtpExpiry(LocalDateTime.now().plusMinutes(OTP_VALIDITY_MINUTES));
//	    eventCreatorRepository.save(eventCreater);
//
//	    sendVerificationEmail(email, generatedOTP);
//	}
//
//	
//	@Override
//	public void resendEmailOTP(EmailRequestDTO emailRequestDTO) 
//	{
//	    String email = emailRequestDTO.getEmail();
//
//	    EventCreater eventCreater = eventCreatorRepository.findByEmail(email)
//	            .orElseThrow(() -> new UserNotFoundException("No user found with this email. Please register first."));
//
//	    // If already verified, don’t resend
//	    if (eventCreater.isEmailVerified()) 
//	    {
//	        throw new EmailAlreayExistsException("Email is already verified. Please login.");
//	    }
//
//	    // Generate a fresh OTP
//	    String newOtp = generateOTP();
//	    eventCreater.setOtp(passwordEncoder.encode(newOtp));
//	    eventCreater.setOtpExpiry(LocalDateTime.now().plusMinutes(OTP_VALIDITY_MINUTES));
//	    eventCreatorRepository.save(eventCreater);
//
//	    // Send the OTP again
//	    sendVerificationEmail(email, newOtp);
//	}
//
//
//
//	@Override
//	public void verifyEmailOTP(EmailVerifyRequestDTO emailVerifyRequestDTO) 
//	{
//		EventCreater eventCreater = eventCreatorRepository.findByEmail(emailVerifyRequestDTO.getEmail()).orElseThrow(()-> new UserNotFoundException("User with email "+emailVerifyRequestDTO.getEmail()+" not found"));
//		if (eventCreater.getOtp()==null || eventCreater.getOtpExpiry()==null)
//		{
//			throw new NoOtpRequestFoundException("No OTP request found. Please request a new OTP to verify your email.");
//		}
//		if (eventCreater.getOtpExpiry().isBefore(LocalDateTime.now())) 
//		{
//			throw new OtpExpiredException("OTP has expired.Please request a new one.");
//		}
//		if (!passwordEncoder.matches(emailVerifyRequestDTO.getOtp(), eventCreater.getOtp()))
//		{
//			throw new OTPMismatchException(" Invalid OTP. Please check and try again.");
//		}
//		eventCreater.setEmailVerified(true);
//		eventCreater.setOtp(null);
//		eventCreater.setOtpExpiry(null);
//		eventCreatorRepository.save(eventCreater);
//	}
//
//	@Override
//	public LoginResponseDTO login(LoginRequestDto loginRequestDto) 
//	{
//		String emailOrMobileNumber = loginRequestDto.getEmailOrmobileNumber();
//		String password = loginRequestDto.getPassword();
//		
//		EventCreater eventCreater = eventCreatorRepository.findByEmail(emailOrMobileNumber)
//				                            .or(() -> eventCreatorRepository.findByMobileNumber(emailOrMobileNumber))
//		                                    .orElse(null);
//		
//		if (eventCreater == null)
//		{
//			throw new UserNotFoundException("User is not found");
//		}
//		if (!passwordEncoder.matches(password, eventCreater.getPassword())) 
//		{
//			throw new AuthenticationException("Invalid Credentials");
//		}
//		
//		String token = jwtUtils.generateToken(emailOrMobileNumber, eventCreater.getRole().name());
//		EventCreatorLoginResponseDTO eventCreatorLoginResponseDTO = EventCreatorLoginResponseDTO.fromEntity(eventCreater);
//		
//
//		return new LoginResponseDTO(token,eventCreatorLoginResponseDTO);
//	}
//	
//	//later we should do for user Account locking
//	@Override
//	public LoginResponseDTO login2(LoginRequestDto loginRequestDto, HttpServletRequest httpServletRequest) 
//	{
//		return null;
//	}
	
	
	
	

//	@Override
//	public void forgotPasswordSendOTP(String email) 
//	{
//		EventCreater eventCreater = eventCreatorRepository.findByEmail(email).orElseThrow(()-> new UserNotFoundException("User with email "+email+" not found"));
//		String generatedOTP = generateOTP();
//		eventCreater.setOtp(passwordEncoder.encode(generatedOTP));
//		eventCreater.setOtpExpiry(LocalDateTime.now().plusMinutes(OTP_VALIDITY_MINUTES));
//		eventCreatorRepository.save(eventCreater);
//		
//		try
//	    {
//	        MimeMessage message = javaMailSender.createMimeMessage();
//	        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
//
//	        helper.setFrom(fromMail);
//	        helper.setTo(email);
//	        helper.setSubject("OTP for Forgot Password - Gifting Application");
//
//	        String emailBody = String.format(
//	                "<!DOCTYPE html>" +
//	                        "<html lang=\"en\">" +
//	                        "<head>" +
//	                        "   <meta charset=\"UTF-8\">" +
//	                        "   <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">" +
//	                        "   <style>" +
//	                        "       body { font-family: Arial, sans-serif; background-color: #f4f4f4; margin: 0; padding: 0; }" +
//	                        "       .container { padding: 20px; background-color: #ffffff; max-width: 600px; margin: auto; border: 1px solid #e0e0e0; border-radius: 8px; }" +
//	                        "       .header { background-color: #4CAF50; padding: 20px; border-top-left-radius: 8px; border-top-right-radius: 8px; color: #ffffff; text-align: center; }" +
//	                        "       .header h1 { margin: 0; font-size: 24px; }" +
//	                        "       .content { padding: 20px; color: #333333; }" +
//	                        "       .content p { line-height: 1.6; font-size: 16px; }" +
//	                        "       .otp { font-size: 24px; font-weight: bold; color: #ff5722; background-color: #fff3e0; padding: 10px; text-align: center; border-radius: 5px; margin: 15px 0; }" +
//	                        "       .footer { background-color: #4CAF50; padding: 15px; text-align: center; color: #ffffff; border-bottom-left-radius: 8px; border-bottom-right-radius: 8px; font-size: 14px; }" +
//	                        "       .support { background-color: #e0f7fa; padding: 10px; margin: 20px 0; border-radius: 5px; text-align: center; }" +
//	                        "       a { color: #00796b; text-decoration: none; }" +
//	                        "   </style>" +
//	                        "</head>" +
//	                        "<body>" +
//	                        "   <div class=\"container\">" +
//	                        "       <div class=\"header\">" +
//	                        "           <h1>Gifting Application - Forgot Password</h1>" +
//	                        "       </div>" +
//	                        "       <div class=\"content\">" +
//	                        "           <p>Dear %s,</p>" +
//	                        "           <p>We received a request to reset the password for your account associated with this email address  (<strong>%s</strong>).</p>" +
//	                        "           <p>Please use the following One-Time Password (OTP) to reset your password:</p>" +
//	                        "           <div class=\"otp\">%s</div>" +
//	                        "           <p>If you did not request this, please ignore this email or contact our support team.</p>" +
//	                        "           <div class=\"support\">" +
//	                        "               <p>For assistance, contact us at <a href=\"mailto:support@techpixe.com\">info@techpixe.com</a>.</p>" +
//	                        "           </div>" +
//	                        "       </div>" +
//	                        "       <div class=\"footer\">" +
//	                        "           <p>Thank you, <br>The TechPixe Team</p>" +
//	                        "           <p>&copy; 2024 TechPixe. All rights reserved.</p>" +
//	                        "       </div>" +
//	                        "   </div>" +
//	                        "</body>" +
//	                        "</html>",
//	                email,          // Dear %s
//	                email,          // email in (<strong>%s</strong>)
//	                generatedOTP    // OTP
//	        );
//
//	        helper.setText(emailBody, true);
//	        javaMailSender.send(message);
//	    }
//	    catch (MessagingException e)
//	    {
//	        throw new RuntimeException("Failed to send email", e);
//	    }
//		
//		
//	}

//	@Override
//	public void forgotPasswordVerifyOTP(ForgotPasswordDTO forgotPasswordDTO) 
//	{
//		EventCreater eventCreater = eventCreatorRepository.findByEmail(forgotPasswordDTO.getEmail()).orElseThrow(()-> new UserNotFoundException("User with email "+forgotPasswordDTO.getEmail()+" not found"));
//		if (eventCreater.getOtp()== null || eventCreater.getOtpExpiry()==null) 
//		{
//			throw new NoOtpRequestFoundException("OTP is not requested or OTP expired");
//		}
//		if (eventCreater.getOtpExpiry().isBefore(LocalDateTime.now())) 
//		{
//			throw new OtpExpiredException("OTP Expired");
//		}
//		if (!passwordEncoder.matches(forgotPasswordDTO.getOtp(), eventCreater.getOtp())) 
//		{
//			throw new OTPMismatchException("OTP does not match");
//		}
//		
//		eventCreater.setPassword(passwordEncoder.encode(forgotPasswordDTO.getPassword()));
//		eventCreater.setOtp(null);
//		eventCreater.setOtpExpiry(null);
//		eventCreatorRepository.save(eventCreater);
//	}
	
	

}
