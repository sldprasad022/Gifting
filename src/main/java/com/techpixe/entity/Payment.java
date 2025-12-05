package com.techpixe.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Payment 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long pId;
	
	private String razorpayPaymentId;
    private String razorpayOrderId;
    private String signature;
    private String status; // SUCCESS, FAILED

    private BigDecimal amount;
    private String currency;
    
    //Event Creator data
    private Long eventCreatorId;
    
    //Event related data
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="event_id", nullable = false)
    @JsonBackReference
    private Event event;
    
    private String eventName;
    
    //user related data
    private String userName;
    private String mobileNumber;
    
    private LocalDateTime createdAt;
    
}
