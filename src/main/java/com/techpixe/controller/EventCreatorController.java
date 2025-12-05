package com.techpixe.controller;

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

import com.techpixe.dto.ApiResponse;
import com.techpixe.dto.BankDetailsCreateRequestDTO;
import com.techpixe.dto.BankDetailsResponseDTO;
import com.techpixe.dto.ChangePasswordRequestDTO;
import com.techpixe.dto.EventPaymentUsersDetailsResponseDTO;
import com.techpixe.dto.EventResponseDTO;
import com.techpixe.dto.WalletAmountDTORecord;
import com.techpixe.dto.WalletAmountWithdrawlRequestDTO;
import com.techpixe.repository.WalletAmountWithdrawlRequestRepository;
import com.techpixe.service.BankDetailsForEventCreatorService;
import com.techpixe.service.EventCreatorService;
import com.techpixe.service.EventService;
import com.techpixe.service.PaymentService;
import com.techpixe.service.WalletAmountWithdrawlRequestService;
import com.techpixe.service.WalletService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/event-creator")
@Tag(name="Event Creator", description = "Event Creator Related API's")
public class EventCreatorController 
{
	@Autowired
	private EventCreatorService eventCreatorService;
	
	@Autowired
	private EventService eventService;
	
	@Autowired
	private PaymentService paymentService;
	
	@Autowired
	private BankDetailsForEventCreatorService bankDetailsForEventCreatorService;
	
	@Autowired
	private WalletService walletService;
	
	@Autowired
	private WalletAmountWithdrawlRequestService walletAmountWithdrawlRequestService;
	
	@PostMapping("/change-password/{id}")
	@Operation(summary = "Change Event Creator Password",
	   			description = "Changes the password of an Event Creator identified by their ID. " +"The new password and confirm password should be provided in the request body."
			  )
	public ResponseEntity<ApiResponse<Void>> changePassword(@PathVariable Long id, @RequestBody ChangePasswordRequestDTO changePasswordRequestDTO)
	{
		eventCreatorService.changePassword(id, changePasswordRequestDTO);
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK.value(),"Password changed successfully" , null));
	}
	
	@GetMapping("/{eventCreatorId}/total-wallet-amount")
	@Operation(summary = "Event Creator Wallet Amount", description = "Event Creator Wallet Amount based on `EventCreatorId`")
	public ResponseEntity<ApiResponse<WalletAmountDTORecord>> getWalletAmount(@PathVariable Long eventCreatorId)
	{
		WalletAmountDTORecord result = walletService.getWalletAmount(eventCreatorId);
		return ResponseEntity.ok(ApiResponse.success(200, "Total Wallet Amount retrieved successfully", result));
	}
	
	@GetMapping("/{eventCreatorId}/total-events-list")
	@Operation(summary = "Total Events of Event creator", description = "Total Events data of a `Event creator` ")
	public ResponseEntity<ApiResponse<Page<EventResponseDTO>>> getAllEventsOfEventCreators(@PathVariable Long eventCreatorId, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size)
	{
		Page<EventResponseDTO> result = eventService.getAllEventsOfEventCreators(eventCreatorId, page, size);
		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK.value(), "Total events data fetched successfully", result));
	}
	
	
	@PostMapping("/{eventCreatorId}/save-bank-details")
	@Operation(summary = "Adding bank details for Event Creator", description = "Adding bank details for `Event Creator`")
	public ResponseEntity<ApiResponse<Void>> saveBankDetails(@PathVariable Long eventCreatorId, @RequestBody BankDetailsCreateRequestDTO bankDetailsCreateRequestDTO)
	
	{
		bankDetailsForEventCreatorService.saveBankDetails(eventCreatorId, bankDetailsCreateRequestDTO);
		return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(201, "Bank details saved successfully" , null));
	}
	
	
	@GetMapping("/{eventCreatorId}/bank-details-info")
	@Operation(summary = "Event Creator Bank details information", description = "Bank details information of `Event Creator`")
	public ResponseEntity<ApiResponse<BankDetailsResponseDTO>> getEventCreatorBankInfo(@PathVariable Long eventCreatorId)
	{
		BankDetailsResponseDTO result= bankDetailsForEventCreatorService.getEventCreatorBankDetails(eventCreatorId);
		return ResponseEntity.ok(ApiResponse.success(201, "Event Creator Bank details data retrieved successfully", result));
	}
	
	
	@PutMapping("/update-bank-details/{eventCreatorId}")
	@Operation(summary = "Update Bank details", description = "Update Bank details information of a `Event Creator`")
	public ResponseEntity<ApiResponse<Void>> updateBankDetails(@PathVariable Long eventCreatorId,@RequestBody BankDetailsCreateRequestDTO bankDetailsCreateRequestDTO) 
	{
	    bankDetailsForEventCreatorService.updateBankDetails(eventCreatorId, bankDetailsCreateRequestDTO);
	    return ResponseEntity.ok(ApiResponse.success(200, "Bank details updated successfully", null));
	}

	
	@GetMapping("/{eventId}/event/payment/users-data")
	@Operation(summary = "User's payment data based on Event", description = "User's payment data based on Event")
	public ResponseEntity<ApiResponse<Page<EventPaymentUsersDetailsResponseDTO>>> eventPaidPaymentUsersData(@PathVariable Long eventId, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size)
	{
		Page<EventPaymentUsersDetailsResponseDTO> result = paymentService.eventPaidPaymentUsersData(eventId, page, size);
		return ResponseEntity.ok(ApiResponse.success(200, "Users data retrieved based on event whoever has done the payment", result));
	}
	
//	@GetMapping("/{eventCreatorId}/event/{eventId}/total-amount")
	@GetMapping("/event/{eventId}/event-creator/{eventCreatorId}/total-amount")
	@Operation(summary = "Total User's Payment Amount for Specific Event", description = "Total payment amount collected for a specific `Event` by a specific `Event creator`.")
	public ResponseEntity<ApiResponse<Long>> getTotalEventPaymentAmount(@PathVariable Long eventId, @PathVariable Long eventCreatorId)
	{
		Long result = paymentService.getTotalPaymentAmount(eventId, eventCreatorId);
		return ResponseEntity.ok(ApiResponse.success(200, "Total Amount retrieved based on event", result));
	}
	
//	@GetMapping("/{eventCreatorId}/payments/total-amount")
	@GetMapping("/event-creator/{eventCreatorId}/payments/total-amount")
	@Operation(summary = "Total all events amount of  specific Event Creator ", description = "`Total` all events `amount` of  `specific Event Creator` ")
	public ResponseEntity<ApiResponse<Long>> getTotalAllEventsAmountByEventCreator(@PathVariable Long eventCreatorId)
	{
		Long result = paymentService.getTotalAllEventsAmountByEventCreator(eventCreatorId);
		return ResponseEntity.ok(ApiResponse.success(200, "Total amount for all events retrieved successfully",result));
	}
	
	@PostMapping("/{eventCreatorId}/wallet-amount/create-request-withdrawl")
	@Operation(summary = "Wallet Amount Withdrawl request ", description = "`Wallet amount withdrawl request`")
	public ResponseEntity<ApiResponse<Void>> createWithdrawlRequest(@PathVariable Long eventCreatorId,@Valid @RequestBody WalletAmountWithdrawlRequestDTO walletAmountWithdrawlRequestDTO)
	{
		walletAmountWithdrawlRequestService.createWithdrawlRequest(eventCreatorId, walletAmountWithdrawlRequestDTO);
		return ResponseEntity.ok(ApiResponse.success(200, "with drawl request submitted successfully", null));
	}
	
//	@GetMapping("/{eventCreatorId}/amount-withdrawl-request/permission")
//	@Operation(summary = "Permission for New Wallet Amount Withdrawl request", description = "`Permission` for `New Wallet Amount Withdrawl request` to `Event Creator`")
//	public ResponseEntity<ApiResponse<Boolean>> newWalletAmountWithDrawlRequestPermission(@PathVariable Long eventCreatorId)
//	{
//		boolean resultStatus = walletAmountWithdrawlRequestService.newWalletAmountWithDrawlRequestPermission(eventCreatorId);
//		return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK.value(), "Permission for allowing new wallet amount withdrawl request", resultStatus));
//	}
	
	@GetMapping("/{eventCreatorId}/amount-withdrawl-request/permission")
	@Operation( summary = "Permission for New Wallet Amount Withdrawl request",description = "`Permission` for `New Wallet Amount Withdrawl request` to `Event Creator`")
	public ResponseEntity<ApiResponse<Boolean>> newWalletAmountWithDrawlRequestPermission(@PathVariable Long eventCreatorId)         
	{
	    boolean resultStatus = walletAmountWithdrawlRequestService.newWalletAmountWithDrawlRequestPermission(eventCreatorId);
	    // Conditional message based on resultStatus
	    String message = resultStatus ? "Permission granted for new wallet amount withdrawl request": "Permission denied for new wallet amount withdrawl request";
	    return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK.value(), message, resultStatus));
	}

	
	
	
	
	
	
}
