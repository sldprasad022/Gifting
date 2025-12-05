package com.techpixe.service;

import java.math.BigDecimal;

import org.springframework.data.domain.Page;

import com.techpixe.dto.EventPaymentUsersDetailsResponseDTO;
import com.techpixe.dto.PaymentVerificationRequest;
import com.techpixe.entity.OrderEntity;

public interface PaymentService 
{
	OrderEntity createOrder(int amount) throws Exception;
	
	// Verify payment and save all details
    void verifyPayment(PaymentVerificationRequest request) throws Exception;
    
    Page<EventPaymentUsersDetailsResponseDTO> eventPaidPaymentUsersData(Long eventId,int page, int size);
    
    public Long getTotalPaymentAmount(Long eventId, Long eventCreatorId);
    
    public Long getTotalAllEventsAmountByEventCreator(Long eventCreatorId);
    
    public BigDecimal getTotalSuccessAmount();
    
    
}
