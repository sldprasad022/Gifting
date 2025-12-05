package com.techpixe.exception;

import java.util.*;
import org.springframework.http.*;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.NoHandlerFoundException;

import com.techpixe.dto.ApiResponse;

import org.springframework.web.HttpRequestMethodNotSupportedException;

@ControllerAdvice
public class GlobalExceptionHandler 
{

    // 1️ Validation errors (from @Valid or @Validated)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidationExceptions(MethodArgumentNotValidException ex) {
    	
        List<Map<String, String>> errorList = new ArrayList<>();

        for (FieldError error : ex.getBindingResult().getFieldErrors())
        {
            Map<String, String> err = new HashMap<>();
            err.put("field", error.getField());
            err.put("message", error.getDefaultMessage());
            errorList.add(err);
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.failure(HttpStatus.BAD_REQUEST.value(), "Validation Failed", errorList));
    }

    // 2️ Invalid HTTP method (e.g., POST used instead of GET)
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ApiResponse<Object>> handleMethodNotAllowed(HttpRequestMethodNotSupportedException ex)
    {
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).body(ApiResponse.failure(HttpStatus.METHOD_NOT_ALLOWED.value(), ex.getMessage()));
    }

    // 3️  Invalid URL or endpoint
    @ExceptionHandler(NoHandlerFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleNotFound(NoHandlerFoundException ex) 
    {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.failure(HttpStatus.NOT_FOUND.value(), "URL does not exist"));
    }

    
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ApiResponse<Object>> handleResponseStatusException(ResponseStatusException ex)
    {
        return ResponseEntity.status(ex.getStatusCode()).body(ApiResponse.failure(ex.getStatusCode().value(), ex.getReason()));
    }

    
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleUserNotFound(UserNotFoundException ex)
    {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.failure(HttpStatus.NOT_FOUND.value(), ex.getMessage()));
    }
    
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiResponse<Object>> handleAuthenticationException(AuthenticationException ex)
    {
    	return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ApiResponse.failure(HttpStatus.UNAUTHORIZED.value(), ex.getMessage()));
    }

    
    @ExceptionHandler(PasswordMismatchException.class)
    public ResponseEntity<ApiResponse<Object>> handlePasswordMismatch(PasswordMismatchException ex)
    {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.failure(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }
    
    @ExceptionHandler(IncorrectOldPasswordException.class)
    public ResponseEntity<ApiResponse<Object>> handleIncorrectOldPassword(IncorrectOldPasswordException ex)
    {
    	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.failure(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }

    
    @ExceptionHandler(EmailNotVerifiedException.class)
    public ResponseEntity<ApiResponse<Object>> handleEmailNotVerified(EmailNotVerifiedException ex) 
    {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.failure(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }
    
    @ExceptionHandler(OtpExpiredException.class)
    public ResponseEntity<ApiResponse<Object>> handleOTPExpired(OtpExpiredException ex)
    {
    	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.failure(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }

    
    @ExceptionHandler(NoOtpRequestFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleNoOtpRequestFound(NoOtpRequestFoundException ex) 
    {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.failure(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }
    
    @ExceptionHandler(EmailAlreayExistsException.class)
    public ResponseEntity<ApiResponse<Object>> handleEmailAlreadyExists(EmailAlreayExistsException ex)
    {
    	return ResponseEntity.status(HttpStatus.CONFLICT).body(ApiResponse.failure(HttpStatus.CONFLICT.value(), ex.getMessage()));
    }
    
    @ExceptionHandler(MobileNumberAlreadyExistsException.class)
    public ResponseEntity<ApiResponse<Object>> handleMobileNumberAlreadyExists(MobileNumberAlreadyExistsException ex)
    {
    	return ResponseEntity.status(HttpStatus.CONFLICT).body(ApiResponse.failure(HttpStatus.CONFLICT.value(), ex.getMessage()));
    }
    
    @ExceptionHandler(EventNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleEventNotFound(EventNotFoundException ex)
    {
    	return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.failure(HttpStatus.NOT_FOUND.value(), ex.getMessage()));
    }
    
    @ExceptionHandler(LinkExpiredException.class)
    public ResponseEntity<ApiResponse<Object>> handleLinkExpired(LinkExpiredException ex)
    {
    	return ResponseEntity.status(HttpStatus.GONE).body(ApiResponse.failure(HttpStatus.GONE.value(), ex.getMessage()));
    }
    
    @ExceptionHandler(PaymentVerificationFailedException.class)
    public ResponseEntity<ApiResponse<Object>> handlePaymentFailed(PaymentVerificationFailedException ex)
    {
    	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.failure(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }
    
    @ExceptionHandler(MobileNumberNotVerifiedException.class)
    public ResponseEntity<ApiResponse<Object>> handleMobileNumberNotVerified(MobileNumberNotVerifiedException ex)
    {
    	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.failure(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }
    
    @ExceptionHandler(InsufficientWalletBalanceException.class)
    public ResponseEntity<ApiResponse<Object>> handleInsufficientWalletBalance(InsufficientWalletBalanceException ex)
    {
    	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.failure(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }
    
    @ExceptionHandler(InvalidWithdrawalAmountException.class)
    public ResponseEntity<ApiResponse<Object>> handleInvalidWithDrawlAmount(InvalidWithdrawalAmountException ex)
    {
    	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.failure(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }
    
    @ExceptionHandler(InvalidRequestException.class)
    public ResponseEntity<ApiResponse<Object>> handleInvalidRequest(InvalidRequestException ex)
    {
    	return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.failure(HttpStatus.NOT_FOUND.value(), ex.getMessage()));
    }
    
    @ExceptionHandler(InvalidSettlementAmountException.class)
    public ResponseEntity<ApiResponse<Object>> handleInvalidSettleAmount(InvalidSettlementAmountException ex)
    {
    	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.failure(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }
    
    
    @ExceptionHandler(WithdrawAmountNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleWithDrawAmountNot(WithdrawAmountNotFoundException ex)
    {
    	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.failure(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }
    
 
    // 
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGlobalException(Exception ex) 
    {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ApiResponse.failure(HttpStatus.INTERNAL_SERVER_ERROR.value(), "Something went wrong.  Please try again later."));
    }
}
