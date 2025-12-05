package com.techpixe.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import com.techpixe.entity.Payment;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventPaymentUsersDetailsResponseDTO 
{
	//user related data
    private String userName;
    private String mobileNumber;
    
  //payment data
    private String status; // SUCCESS, FAILED
    private BigDecimal amount;
    private String currency;
    private LocalDateTime createdAt;
    
  //Event Data
    private Long eventId;
    private String eventName;
    
	//Event creator Data
	private Long eventCreatorId;
	
    public static EventPaymentUsersDetailsResponseDTO fromEntity(Payment payment)
    {
    	return new EventPaymentUsersDetailsResponseDTO(payment.getUserName(),payment.getMobileNumber(),payment.getStatus(),payment.getAmount(),payment.getCurrency(),payment.getCreatedAt(),
    			payment.getEvent().getEventId(),payment.getEventName(),payment.getEventCreatorId());
    }
    
    public static Page<EventPaymentUsersDetailsResponseDTO> fromEntityPage(Page<Payment> paymentsPage)
    {
    	List<EventPaymentUsersDetailsResponseDTO> data = paymentsPage.getContent()
    				.stream()
    				.map(EventPaymentUsersDetailsResponseDTO :: fromEntity)
    				.collect(Collectors.toList());
    	
    	return new PageImpl<>(data, paymentsPage.getPageable(),paymentsPage.getTotalElements());
    }
    
   
}
