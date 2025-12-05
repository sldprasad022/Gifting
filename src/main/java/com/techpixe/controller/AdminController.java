package com.techpixe.controller;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.techpixe.dto.AdminSignupDTO;
import com.techpixe.dto.ApiResponse;
import com.techpixe.dto.EventCreatorListResponse;
import com.techpixe.dto.EventCreatorResponseDTO;
import com.techpixe.dto.EventCreatorsCountDTO;
import com.techpixe.dto.EventPaymentUsersDetailsResponseDTO;
import com.techpixe.dto.WalletAmountWithdrawlRequestUpdateDTO;
import com.techpixe.dto.WithDrawlWalletAmountRequestResponseDTO;
import com.techpixe.service.AdminService;
import com.techpixe.service.EventCreatorService;
import com.techpixe.service.PaymentService;
import com.techpixe.service.WalletAmountWithdrawlRequestService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/admin")
@Tag(name="Admin", description = "Admin Related API's")
public class AdminController 
{
	@Autowired
	private EventCreatorService eventCreatorService;
	
	@Autowired
	private AdminService adminService;
	
	@Autowired
	private PaymentService paymentService;
	
	@Autowired
	private WalletAmountWithdrawlRequestService walletAmountWithdrawlRequestService;
	
	@PutMapping("/toggle-status/{eventCreatorId}")
	@Operation(summary = "Toggle Event Creator Status",description = "Activates or deactivates an Event Creator based on their current status.")
	public ResponseEntity<ApiResponse<String>> toggleStatus(@PathVariable Long eventCreatorId)
	{
		String result = eventCreatorService.toggleEventCreatorStatus(eventCreatorId);
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK.value(), result, null));
	}
	
//	@GetMapping("/total-event-creators-list")
//	@Operation(summary = "Get paginated Event Creators list",description = "Retrieves a paginated list of all Event Creators, regardless of their active status.")
//	public ResponseEntity<ApiResponse<Page<EventCreatorResponseDTO>>> totalEventCreatorsList(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size)
//	{
//		Page<EventCreatorResponseDTO> result = eventCreatorService.totalEventCreators(page, size);
//		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK.value(), "Paginated Event creators  data retrieved successfully", result));
//	}
	
	@GetMapping("/event-creators-list")
	@Operation(summary = "Get paginated Event Creators by status",description = "Retrieves a paginated list of Event Creators filtered by active or inactive status. " +"Pass `active=true` for active creators, `active=false` for inactive creators.")
	public ResponseEntity<ApiResponse<Page<EventCreatorResponseDTO>>> totalActiveEventCreatorList(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size, @RequestParam boolean active)
	{
		Page<EventCreatorResponseDTO> result = eventCreatorService.activeEventCreators(page, size,active);
		String message = active ? "Paginated Active Event Creators data retrieved successfully":"Paginated Inactive Event Creators data retrieved successfully";
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK.value(), message, result));
	}
	
	@GetMapping("/total-event-creators-summary")
	@Operation(summary = "Event creators summary", description = "Event creators summary `total event creators`+ `active event creators`+`inactive event creators`")
	public ResponseEntity<ApiResponse<EventCreatorsCountDTO>> getEventCreatorsSummary()
	{
		EventCreatorsCountDTO result = eventCreatorService.getEventCreatorsSummary();
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK.value(), "Event Creators count retrieved successfully", result));
	}
	
	
	@GetMapping("/total-wallet-amount-withdrawl-requests")
	@Operation(summary = "Total wallet amount withdrawl requests", description = "`Total wallet amount withdrawl requests`")
	public ResponseEntity<ApiResponse<Page<WithDrawlWalletAmountRequestResponseDTO>>> getAllWithdrawlWalletAmountRequests(@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "10") int size)
	{
		Page<WithDrawlWalletAmountRequestResponseDTO> result = walletAmountWithdrawlRequestService.getAllWithdrawlWalletAmountRequests(page, size);
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK.value(), "Total Wallet Amount withdrawl requests retrieved successfully", result));
	}
	
	
	@PutMapping("/{walletWithdrawlRequestId}/withdrawl-amount-transaction")
	@Operation(summary = "Admin upload Withdrawl Amount request data Transaction", description = "`Admin upload Withdrawl Amount request data Transaction`")
	public ResponseEntity<ApiResponse<Void>>  updatewithdrawlTransactionAmountRequest(@PathVariable Long walletWithdrawlRequestId,@RequestBody WalletAmountWithdrawlRequestUpdateDTO walletAmountWithdrawlRequestUpdateDTO)
	{
		walletAmountWithdrawlRequestService.updatewithdrawlTransactionAmountRequest(walletWithdrawlRequestId, walletAmountWithdrawlRequestUpdateDTO);
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK.value(), "Withdrawl amount request completed successfully", null));
	}
	
	@GetMapping("/{eventId}/event/payment/users-data")
	@Operation(summary = "User's payment data based on Event", description = "User's payment data based on Event")
	public ResponseEntity<ApiResponse<Page<EventPaymentUsersDetailsResponseDTO>>> eventPaidPaymentUsersData(@PathVariable Long eventId, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size)
	{
		Page<EventPaymentUsersDetailsResponseDTO> result = paymentService.eventPaidPaymentUsersData(eventId, page, size);
		return ResponseEntity.ok(ApiResponse.success(200, "Users data retrieved based on event whoever has done the payment", result));
	}
	
	
	@GetMapping("/total-event-creators-list")
	@Operation(summary = "Get paginated Event Creators list", description = "Retrieves a paginated list of all Event Creators with revenue included.")
	public ResponseEntity<ApiResponse<Page<EventCreatorListResponse>>> totalEventCreatorsList(@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "10") int size)
	{
	    Page<EventCreatorListResponse> result = eventCreatorService.totalEventCreatorsList(page, size);
	    return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK.value(), "Paginated Event creators data retrieved successfully",result));   
	}
	
	@GetMapping("/total-payments-amount")
	@Operation(summary = "Total Payments Amount", description = "`Total Payments Amount`")
	public ResponseEntity<ApiResponse<BigDecimal>> getTotalSuccessAmount()
	{
		BigDecimal  totalAmount = paymentService.getTotalSuccessAmount();
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK.value(), "Total payments amount retrieved successfully", totalAmount));
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
//	@PostMapping("/register-admin")
//	public ResponseEntity<ApiResponse<Void>> registerAdmin(@RequestBody AdminSignupDTO adminSignupDTO)
//	{
//		adminService.registerAdmin(adminSignupDTO);
//		return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(201, "Created successfully", null));
//	}

}
