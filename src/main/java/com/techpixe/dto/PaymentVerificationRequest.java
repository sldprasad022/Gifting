package com.techpixe.dto;

import java.math.BigDecimal;

import com.techpixe.entity.Event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentVerificationRequest 
{
	private String razorpay_order_id;
    private String razorpay_payment_id;
    private String razorpay_signature;

    private BigDecimal amount;
    private String currency;

    private Long eventCreatorId;

    private Event event;
    private String eventName;

    private String userName;
    private String mobileNumber;
}
