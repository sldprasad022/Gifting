package com.techpixe.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.techpixe.dto.ApiResponse;
import com.techpixe.dto.PaymentVerificationRequest;
import com.techpixe.entity.OrderEntity;
import com.techpixe.service.PaymentService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/api/v1/payment")
public class PaymentController 
{
	@Autowired
	private PaymentService paymentService;
	
	@PostMapping("/create")
	@Operation(summary = "Create Razorpay Order", description = "Creates a Razorpay order with the specified amount. Returns order details required for payment.")
	public ResponseEntity<ApiResponse<OrderEntity>> createOrder(@RequestParam int amount) throws Exception
	{
		OrderEntity result = paymentService.createOrder(amount);
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK.value(), "Razor Pay Order created successfully", result));
	}
	
	@PostMapping("/verify")
	@Operation(summary = "Verify Payment", description = "Verifies a Razorpay payment using the provided payment details and updates the system if successful.")
	public ResponseEntity<ApiResponse<Void>> verifyPayment(@RequestBody PaymentVerificationRequest request) throws Exception
	{
		paymentService.verifyPayment(request);
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK.value(), "Payment verified successfully!", null));
	}
}
