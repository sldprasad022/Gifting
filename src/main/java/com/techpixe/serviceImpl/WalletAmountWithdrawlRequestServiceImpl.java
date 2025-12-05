package com.techpixe.serviceImpl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.techpixe.dto.WalletAmountWithdrawlRequestDTO;
import com.techpixe.dto.WalletAmountWithdrawlRequestUpdateDTO;
import com.techpixe.dto.WithDrawlWalletAmountRequestResponseDTO;
import com.techpixe.entity.EventCreater;
import com.techpixe.entity.Wallet;
import com.techpixe.entity.WalletAmountWithdrawlRequest;
import com.techpixe.enums.WithdrawlRequestStatus;
import com.techpixe.exception.InsufficientWalletBalanceException;
import com.techpixe.exception.InvalidRequestException;
import com.techpixe.exception.InvalidSettlementAmountException;
import com.techpixe.exception.InvalidWithdrawalAmountException;
import com.techpixe.exception.UserNotFoundException;
import com.techpixe.exception.WalletNotFoundException;
import com.techpixe.exception.WithdrawAmountNotFoundException;
import com.techpixe.repository.EventCreatorRepository;
import com.techpixe.repository.WalletAmountWithdrawlRequestRepository;
import com.techpixe.repository.WalletRepository;
import com.techpixe.service.WalletAmountWithdrawlRequestService;
import com.techpixe.service.WalletService;

import jakarta.transaction.Transactional;

@Service
public class WalletAmountWithdrawlRequestServiceImpl implements WalletAmountWithdrawlRequestService
{
	@Autowired
	private WalletAmountWithdrawlRequestRepository walletAmountWithdrawlRequestRepository;
	
	@Autowired
	private WalletRepository walletRepository;
	
	@Autowired
	private EventCreatorRepository eventCreatorRepository;
	
	@Autowired
	private WalletService walletService;

//	@Override
//	public void createWithdrawlRequest(Long eventCreatorId,WalletAmountWithdrawlRequestDTO walletAmountWithdrawlRequestDTO) 
//	{
//		EventCreater eventCreater = eventCreatorRepository.findById(eventCreatorId).orElseThrow(()-> new UserNotFoundException("Event creator with this "+eventCreatorId+" not found"));
//		
//		//Wallet Balance Validation
//		//here, we are checking wheather the event creator having the withdrawl request amount or not
//		Wallet wallet = walletRepository.findByEventCreatorEventCreatorId(eventCreatorId);
//		if (wallet == null)
//		{
//	        throw new RuntimeException("Wallet not found for Event Creator ID: " + eventCreatorId);
//	    }
//		Double totalWalletBalanceAmount = wallet.getEventCreatorWalletBalanceAmount();
//		if (walletAmountWithdrawlRequestDTO.getWithDrawlAmount()>totalWalletBalanceAmount) 
//		{
//			throw new InsufficientWalletBalanceException("Insufficient Balance. Available Balance "+totalWalletBalanceAmount);
//		}
//		
//		// Validation: amount + voucherAmount <= withdrawAmount
//		Double withDrawlAmount = walletAmountWithdrawlRequestDTO.getWithDrawlAmount();
//		Double amount = walletAmountWithdrawlRequestDTO.getAmount();
//		Double voucherAmount = walletAmountWithdrawlRequestDTO.getVoucherAmount();
//		if ((amount+voucherAmount)>withDrawlAmount)
//		{
//			throw new InvalidWithdrawalAmountException("Amount and Voucher Amount Should not exceed the with drawl amount");
//		}
//		
//		WalletAmountWithdrawlRequest walletAmountWithdrawlRequest = new WalletAmountWithdrawlRequest();
//		
//		walletAmountWithdrawlRequest.setWithDrawlAmount(walletAmountWithdrawlRequestDTO.getWithDrawlAmount());
//		
//		walletAmountWithdrawlRequest.setSelectedAmount(walletAmountWithdrawlRequestDTO.isSelectedAmount());
//		walletAmountWithdrawlRequest.setSelectedVouchers(walletAmountWithdrawlRequestDTO.isSelectedVouchers());
//		walletAmountWithdrawlRequest.setAmount(walletAmountWithdrawlRequestDTO.getAmount());
//		walletAmountWithdrawlRequest.setVoucherAmount(walletAmountWithdrawlRequestDTO.getVoucherAmount());
//		walletAmountWithdrawlRequest.setVoucherName(walletAmountWithdrawlRequestDTO.getVoucherName());
//		
//		walletAmountWithdrawlRequest.setWithdrawlRequestStatus(WithdrawlRequestStatus.PENDING);
//		walletAmountWithdrawlRequest.setCreatedAt(LocalDateTime.now());
//		walletAmountWithdrawlRequest.setEventCreater(eventCreater);
//		
//		walletAmountWithdrawlRequestRepository.save(walletAmountWithdrawlRequest);
//		
//	}
	
	
//	@Override
//	public void createWithdrawlRequest(Long eventCreatorId, WalletAmountWithdrawlRequestDTO dto) 
//	{
//
//	    //Validate Event Creator
//	    EventCreater eventCreater = eventCreatorRepository.findById(eventCreatorId)
//	            						.orElseThrow(() -> new UserNotFoundException("Event creator with ID " + eventCreatorId + " not found"));
//	                    
//
//	    //Fetch Wallet
//	    Wallet wallet = walletRepository.findByEventCreatorEventCreatorId(eventCreatorId);
//	    if (wallet == null) 
//	    {
//	        throw new WalletNotFoundException("Wallet not found for Event Creator ID: " + eventCreatorId);
//	    }
//
//	    //Extract amounts
//	    Double withdrawAmount = dto.getWithDrawlAmount();
//	    Double amount = dto.getAmount();
//	    Double voucherAmount = dto.getVoucherAmount();
//
//	    //Validation: At least one option selected
//	    if (!dto.isSelectedAmount() && !dto.isSelectedVouchers()) 
//	    {
//	        throw new InvalidWithdrawalAmountException("At least one option must be selected: Amount or Voucher");
//	    }
//
//	    //Validation: Amount must be positive if selected
//	    if (dto.isSelectedAmount()) 
//	    {
//	        if (amount == null || amount <= 0) 
//	        {
//	            throw new InvalidWithdrawalAmountException("Selected amount must be greater than 0");
//	        }
//	    }
//
//	    //Validation: Voucher amount must be positive if selected
//	    if (dto.isSelectedVouchers()) 
//	    {
//	        if (voucherAmount == null || voucherAmount <= 0) 
//	        {
//	            throw new InvalidWithdrawalAmountException("Selected voucher amount must be greater than 0");
//	        }
//	        
//	        WalletAmountWithdrawlRequest withdrawRequest = new WalletAmountWithdrawlRequest();
//		    withdrawRequest.setWithDrawlAmount(withdrawAmount);
//		    withdrawRequest.setSelectedAmount(false);
//		    withdrawRequest.setSelectedVouchers(dto.isSelectedVouchers());
//		    withdrawRequest.setAmount(null);
//		    withdrawRequest.setVoucherAmount(voucherAmount);
//		    withdrawRequest.setVoucherName(dto.getVoucherName());
//		    withdrawRequest.setWithdrawlRequestStatus(WithdrawlRequestStatus.SUCCESS);
//		    withdrawRequest.setCreatedAt(LocalDateTime.now());
//		    withdrawRequest.setEventCreater(eventCreater);
//		    
//		    walletAmountWithdrawlRequestRepository.save(withdrawRequest);
//		    
//		    //walletService.debitWalletAmount(eventCreatorId, voucherAmount);
//	        
//	        
//	    }
//
//	    //Validation: amount + voucherAmount <= withdrawAmount
//	    if ((amount + voucherAmount) > withdrawAmount)
//	    {
//	        throw new InvalidWithdrawalAmountException("Amount + Voucher Amount must NOT exceed Withdraw Amount");
//	    }
//
//	    //Validation: Wallet has sufficient balance
//	    BigDecimal totalBalance = wallet.getEventCreatorWalletBalanceAmount();
//	    if (withdrawAmount > totalBalance) 
//	    {
//	        throw new InsufficientWalletBalanceException("Insufficient Balance. Available Balance: " + totalBalance);
//	                
//	    }
//
//	    //Create Withdrawal Request
//	    WalletAmountWithdrawlRequest withdrawRequest = new WalletAmountWithdrawlRequest();
//	    withdrawRequest.setWithDrawlAmount(withdrawAmount);
//	    withdrawRequest.setSelectedAmount(dto.isSelectedAmount());
//	    withdrawRequest.setSelectedVouchers(dto.isSelectedVouchers());
//	    withdrawRequest.setAmount(amount);
//	    withdrawRequest.setVoucherAmount(voucherAmount);
//	    withdrawRequest.setVoucherName(dto.getVoucherName());
//	    withdrawRequest.setWithdrawlRequestStatus(WithdrawlRequestStatus.PENDING);
//	    withdrawRequest.setCreatedAt(LocalDateTime.now());
//	    withdrawRequest.setEventCreater(eventCreater);
//
//	    //Save the request
//	    walletAmountWithdrawlRequestRepository.save(withdrawRequest);
//	}
	

// Amount Double data type
//	@Override
//	public void createWithdrawlRequest1(Long eventCreatorId, WalletAmountWithdrawlRequestDTO dto) 
//	{
//
//	    //Validate Event Creator
//	    EventCreater eventCreater = eventCreatorRepository.findById(eventCreatorId)
//	            						.orElseThrow(() -> new UserNotFoundException("Event creator with ID " + eventCreatorId + " not found"));
//	                    
//
//	    //Fetch Wallet
//	    Wallet wallet = walletRepository.findByEventCreatorEventCreatorId(eventCreatorId);
//	    if (wallet == null) 
//	    {
//	        throw new WalletNotFoundException("Wallet not found for Event Creator ID: " + eventCreatorId);
//	    }
//	    
//	    
//	    //Extract amounts
//	    Double withdrawAmount = dto.getWithDrawlAmount();
//	    Double amount = dto.getAmount();
//	    Double voucherAmount = dto.getVoucherAmount();
//	    
//	    //Create Withdrawal Request
//	    WalletAmountWithdrawlRequest withdrawRequest = new WalletAmountWithdrawlRequest();
//	
//	    
//	    //Validation: At least one option selected
//	    if (!dto.isSelectedAmount() && !dto.isSelectedVouchers()) 
//	    {
//	        throw new InvalidWithdrawalAmountException("At least one option must be selected: Amount or Voucher");
//	    }
//
//	    //Validation: Amount must be positive if selected
//	    if (dto.isSelectedAmount() && !dto.isSelectedVouchers()) 
//	    {
//	        if (amount == null || amount <= 0) 
//	        {
//	            throw new InvalidWithdrawalAmountException("Selected amount must be greater than 0");
//	        }
//	        else if(!dto.getAmount().equals(dto.getWithDrawlAmount()))
//	        {
//	        	throw new InvalidWithdrawalAmountException("Amount should be equal to Withdraw Amount");
//	        }
//	        else 
//	        {
//	            //Validation: Wallet has sufficient balance
//	    	    Double totalBalance = wallet.getEventCreatorWalletBalanceAmount();
//	    	    if (withdrawAmount > totalBalance) 
//	    	    {
//	    	        throw new InsufficientWalletBalanceException("Insufficient Balance. Available Balance: " + totalBalance);	    	                
//	    	    } 
//	    	    else 
//	    	    {    	    	
//	    	        withdrawRequest.setWithDrawlAmount(withdrawAmount);
//	    		    withdrawRequest.setSelectedAmount(dto.isSelectedAmount());
//	    		    withdrawRequest.setSelectedVouchers(false);
//	    		    withdrawRequest.setAmount(amount);
//	    		    withdrawRequest.setWithDrawlAmount(dto.getWithDrawlAmount());
//	    		    withdrawRequest.setVoucherAmount(null);
//	    		    withdrawRequest.setVoucherName(null);
//	    		    withdrawRequest.setWithdrawlRequestStatus(WithdrawlRequestStatus.PENDING);
//	    		    withdrawRequest.setCreatedAt(LocalDateTime.now());
//	    		    withdrawRequest.setEventCreater(eventCreater);
//	    	    }
//	    	    
//	        }
//	        
//	        
//	    }
//
//	    //Validation: Voucher amount must be positive if selected
//	    if (dto.isSelectedVouchers() && !dto.isSelectedAmount()) 
//	    {
//	        if (voucherAmount == null || voucherAmount <= 0) 
//	        {
//	            throw new InvalidWithdrawalAmountException("Selected voucher amount must be greater than 0");
//	        }
//	        else if(!dto.getVoucherAmount().equals(dto.getWithDrawlAmount()))
//	        {
//	        	throw new InvalidWithdrawalAmountException("Voucher Amount should be equal to Withdraw Amount");
//	        }
//	        else 
//	        {
//	            //Validation: Wallet has sufficient balance
//	    	    Double totalBalance = wallet.getEventCreatorWalletBalanceAmount();
//	    	    if (withdrawAmount > totalBalance) 
//	    	    {
//	    	        throw new InsufficientWalletBalanceException("Insufficient Balance. Available Balance: " + totalBalance);	    	                
//	    	    } 
//	    	    else 
//	    	    {
//	    	        withdrawRequest.setWithDrawlAmount(withdrawAmount);
//	    		    withdrawRequest.setSelectedAmount(false);
//	    		    withdrawRequest.setSelectedVouchers(dto.isSelectedVouchers());
//	    		    withdrawRequest.setAmount(null);
//	    		    withdrawRequest.setWithDrawlAmount(dto.getWithDrawlAmount());
//	    		    withdrawRequest.setVoucherAmount(dto.getVoucherAmount());
//	    		    withdrawRequest.setVoucherName(dto.getVoucherName());
//	    		    withdrawRequest.setWithdrawlRequestStatus(WithdrawlRequestStatus.SUCCESS);
//	    		    withdrawRequest.setCreatedAt(LocalDateTime.now());
//	    		    withdrawRequest.setEventCreater(eventCreater);
//	    		    
//	    		    //walletService.debitWalletAmount(eventCreatorId, dto.getVoucherAmount());
//	    	    }
//	        }
//	    }
//	    
//	    //Validation: both
//	    if (dto.isSelectedVouchers() && dto.isSelectedAmount()) 
//	    {
//	        if (voucherAmount == null || voucherAmount <= 0 && amount == null || amount <= 0) 
//	        {
//	            throw new InvalidWithdrawalAmountException("Selected voucher amount must be greater than 0");
//	        }
//	        //Validation: amount + voucherAmount <= withdrawAmount
//	        else if ((amount + voucherAmount) != withdrawAmount)   
//	    	{
//	    	    throw new InvalidWithdrawalAmountException("Amount + Voucher Amount should be equal to Withdraw Amount");
//	    	}
//	        else 
//	        {
//	            //Validation: Wallet has sufficient balance
//	    	    Double totalBalance = wallet.getEventCreatorWalletBalanceAmount();
//	    	    if (withdrawAmount > totalBalance) 
//	    	    {
//	    	        throw new InsufficientWalletBalanceException("Insufficient Balance. Available Balance: " + totalBalance);	    	                
//	    	    }
//	    	    else 
//	    	    {
//	    	        withdrawRequest.setWithDrawlAmount(withdrawAmount);
//	    		    withdrawRequest.setSelectedAmount(dto.isSelectedAmount());
//	    		    withdrawRequest.setSelectedVouchers(dto.isSelectedVouchers());
//	    		    withdrawRequest.setAmount(amount);
//	    		    withdrawRequest.setWithDrawlAmount(dto.getWithDrawlAmount());
//	    		    withdrawRequest.setVoucherAmount(dto.getVoucherAmount());
//	    		    withdrawRequest.setVoucherName(dto.getVoucherName());
//	    		    withdrawRequest.setWithdrawlRequestStatus(WithdrawlRequestStatus.HALF_SUCCESS);
//	    		    withdrawRequest.setCreatedAt(LocalDateTime.now());
//	    		    withdrawRequest.setEventCreater(eventCreater);
//	    		    
//	    		    
//	    		    //walletService.debitWalletAmount(eventCreatorId, dto.getVoucherAmount());
//	    	    }
//	        }
//	    }
//	    
//
//	    //Save the request
//	    walletAmountWithdrawlRequestRepository.save(withdrawRequest);
//	}
	
	
//Amount :: Big decimal	
	@Override
	public void createWithdrawlRequest(Long eventCreatorId, WalletAmountWithdrawlRequestDTO dto) 
	{

	    //1️ Validate Event Creator
	    EventCreater eventCreater = eventCreatorRepository.findById(eventCreatorId).orElseThrow(() -> new UserNotFoundException("Event creator with ID " + eventCreatorId + " not found"));
	            

	    //2️ Fetch Wallet
	    Wallet wallet = walletRepository.findByEventCreatorEventCreatorId(eventCreatorId);
	    if (wallet == null) 
	    {
	        throw new WalletNotFoundException("Wallet not found for Event Creator ID: " + eventCreatorId);
	    }

	    //3️ Convert DTO values to BigDecimal
	    BigDecimal withdrawAmount = dto.getWithDrawlAmount() != null ? BigDecimal.valueOf(dto.getWithDrawlAmount()) : BigDecimal.ZERO;
	    BigDecimal amount = dto.getAmount() != null ? BigDecimal.valueOf(dto.getAmount()) : BigDecimal.ZERO;
	    BigDecimal voucherAmount = dto.getVoucherAmount() != null ? BigDecimal.valueOf(dto.getVoucherAmount()) : BigDecimal.ZERO;
	    BigDecimal totalBalance = wallet.getEventCreatorWalletBalanceAmount();

	    //4️ Create withdrawal request entity
	    WalletAmountWithdrawlRequest withdrawRequest = new WalletAmountWithdrawlRequest();

	    //5️ Validation: at least one option selected
	    if (!dto.isSelectedAmount() && !dto.isSelectedVouchers()) 
	    {
	        throw new InvalidWithdrawalAmountException("At least one option must be selected: Amount or Voucher");
	    }

	    //6️ Validation: Amount only
	    if (dto.isSelectedAmount() && !dto.isSelectedVouchers())
	    {
	        if (amount.compareTo(BigDecimal.ZERO) <= 0) 
	        {
	            throw new InvalidWithdrawalAmountException("Selected amount must be greater than 0");
	        }
	        if (!amount.equals(withdrawAmount)) 
	        {
	            throw new InvalidWithdrawalAmountException("Amount should be equal to Withdraw Amount");
	        }
	        if (withdrawAmount.compareTo(totalBalance) > 0) 
	        {
	            throw new InsufficientWalletBalanceException("Insufficient Balance. Available Balance: " + totalBalance);
	        }

	        withdrawRequest.setWithDrawlAmount(withdrawAmount);
	        withdrawRequest.setSelectedAmount(true);
	        withdrawRequest.setSelectedVouchers(false);
	        withdrawRequest.setAmount(amount);
	        withdrawRequest.setVoucherAmount(null);
	        withdrawRequest.setVoucherName(null);
	        withdrawRequest.setWithdrawlRequestStatus(WithdrawlRequestStatus.PENDING);
	        withdrawRequest.setCreatedAt(LocalDateTime.now());
	        withdrawRequest.setEventCreater(eventCreater);
	    }

	    //7️ Validation: Voucher only
	    if (dto.isSelectedVouchers() && !dto.isSelectedAmount()) 
	    {
	        if (voucherAmount.compareTo(BigDecimal.ZERO) <= 0)
	        {
	            throw new InvalidWithdrawalAmountException("Selected voucher amount must be greater than 0");
	        }
	        if (!voucherAmount.equals(withdrawAmount)) 
	        {
	            throw new InvalidWithdrawalAmountException("Voucher Amount should be equal to Withdraw Amount");
	        }
	        if (withdrawAmount.compareTo(totalBalance) > 0) 
	        {
	            throw new InsufficientWalletBalanceException("Insufficient Balance. Available Balance: " + totalBalance);
	        }

	        withdrawRequest.setWithDrawlAmount(withdrawAmount);
	        withdrawRequest.setSelectedAmount(false);
	        withdrawRequest.setSelectedVouchers(true);
	        withdrawRequest.setAmount(null);
	        withdrawRequest.setVoucherAmount(voucherAmount);
	        withdrawRequest.setVoucherName(dto.getVoucherName());
	        withdrawRequest.setWithdrawlRequestStatus(WithdrawlRequestStatus.SUCCESS);
	        withdrawRequest.setCreatedAt(LocalDateTime.now());
	        withdrawRequest.setEventCreater(eventCreater);
	        
	        walletService.debitWalletAmount(eventCreatorId, voucherAmount);
	    }

	    //8️ Validation: Both amount and voucher
	    if (dto.isSelectedAmount() && dto.isSelectedVouchers()) 
	    {
	        if (amount.compareTo(BigDecimal.ZERO) <= 0 && voucherAmount.compareTo(BigDecimal.ZERO) <= 0) 
	        {
	            throw new InvalidWithdrawalAmountException("Amount and Voucher must be greater than 0");
	        }
	        if (!withdrawAmount.equals(amount.add(voucherAmount)))
	        {
	            throw new InvalidWithdrawalAmountException("Amount + Voucher Amount should be equal to Withdraw Amount");
	        }
	        if (withdrawAmount.compareTo(totalBalance) > 0) 
	        {
	            throw new InsufficientWalletBalanceException("Insufficient Balance. Available Balance: " + totalBalance);
	        }

	        withdrawRequest.setWithDrawlAmount(withdrawAmount);
	        withdrawRequest.setSelectedAmount(true);
	        withdrawRequest.setSelectedVouchers(true);
	        withdrawRequest.setAmount(amount);
	        withdrawRequest.setVoucherAmount(voucherAmount);
	        withdrawRequest.setVoucherName(dto.getVoucherName());
	        withdrawRequest.setWithdrawlRequestStatus(WithdrawlRequestStatus.HALF_SUCCESS);
	        withdrawRequest.setCreatedAt(LocalDateTime.now());
	        withdrawRequest.setEventCreater(eventCreater);
	        
	        walletService.debitWalletAmount(eventCreatorId, voucherAmount);
	        
	        
	    }

	    //9️ Save the withdrawal request
	    walletAmountWithdrawlRequestRepository.save(withdrawRequest);
	}
	
	
	public void createWithdrawlRequest1(Long eventCreatorId, WalletAmountWithdrawlRequestDTO dto) 
	{

	    //1️ Validate Event Creator
	    EventCreater eventCreater = eventCreatorRepository.findById(eventCreatorId).orElseThrow(() -> new UserNotFoundException("Event creator with ID " + eventCreatorId + " not found"));
	            

	    //2️ Fetch Wallet
	    Wallet wallet = walletRepository.findByEventCreatorEventCreatorId(eventCreatorId);
	    if (wallet == null) 
	    {
	        throw new WalletNotFoundException("Wallet not found for Event Creator ID: " + eventCreatorId);
	    }

	    //3️ Convert DTO values to BigDecimal
	    BigDecimal withdrawAmount = dto.getWithDrawlAmount() != null ? BigDecimal.valueOf(dto.getWithDrawlAmount()) : BigDecimal.ZERO;
	    BigDecimal amount = dto.getAmount() != null ? BigDecimal.valueOf(dto.getAmount()) : BigDecimal.ZERO;
	    BigDecimal voucherAmount = dto.getVoucherAmount() != null ? BigDecimal.valueOf(dto.getVoucherAmount()) : BigDecimal.ZERO;
	    BigDecimal totalBalance = wallet.getEventCreatorWalletBalanceAmount();

	    //4️ Create withdrawal request entity
	    WalletAmountWithdrawlRequest withdrawRequest = new WalletAmountWithdrawlRequest();

	    //5️ Validation: at least one option selected
	    if (!dto.isSelectedAmount() && !dto.isSelectedVouchers()) 
	    {
	        throw new InvalidWithdrawalAmountException("At least one option must be selected: Amount or Voucher");
	    }

	    //6️ Validation: Amount only
	    if (dto.isSelectedAmount() && !dto.isSelectedVouchers())
	    {
	        if (amount.compareTo(BigDecimal.ZERO) <= 0) 
	        {
	            throw new InvalidWithdrawalAmountException("Selected amount must be greater than 0");
	        }
	        if (!amount.equals(withdrawAmount)) 
	        {
	            throw new InvalidWithdrawalAmountException("Amount should be equal to Withdraw Amount");
	        }
	        if (withdrawAmount.compareTo(totalBalance) > 0) 
	        {
	            throw new InsufficientWalletBalanceException("Insufficient Balance. Available Balance: " + totalBalance);
	        }

	        withdrawRequest.setWithDrawlAmount(withdrawAmount);
	        withdrawRequest.setSelectedAmount(true);
	        withdrawRequest.setSelectedVouchers(false);
	        withdrawRequest.setAmount(amount);
	        withdrawRequest.setVoucherAmount(null);
	        withdrawRequest.setVoucherName(null);
	        withdrawRequest.setWithdrawlRequestStatus(WithdrawlRequestStatus.PENDING);
	        withdrawRequest.setCreatedAt(LocalDateTime.now());
	        withdrawRequest.setEventCreater(eventCreater);
	        
	        walletService.debitWalletAmount(eventCreatorId, withdrawAmount);
	    }

	    //7️ Validation: Voucher only
	    if (dto.isSelectedVouchers() && !dto.isSelectedAmount()) 
	    {
	        if (voucherAmount.compareTo(BigDecimal.ZERO) <= 0)
	        {
	            throw new InvalidWithdrawalAmountException("Selected voucher amount must be greater than 0");
	        }
	        if (!voucherAmount.equals(withdrawAmount)) 
	        {
	            throw new InvalidWithdrawalAmountException("Voucher Amount should be equal to Withdraw Amount");
	        }
	        if (withdrawAmount.compareTo(totalBalance) > 0) 
	        {
	            throw new InsufficientWalletBalanceException("Insufficient Balance. Available Balance: " + totalBalance);
	        }

	        withdrawRequest.setWithDrawlAmount(withdrawAmount);
	        withdrawRequest.setSelectedAmount(false);
	        withdrawRequest.setSelectedVouchers(true);
	        withdrawRequest.setAmount(null);
	        withdrawRequest.setVoucherAmount(voucherAmount);
	        withdrawRequest.setVoucherName(dto.getVoucherName());
	        withdrawRequest.setWithdrawlRequestStatus(WithdrawlRequestStatus.SUCCESS);
	        withdrawRequest.setCreatedAt(LocalDateTime.now());
	        withdrawRequest.setEventCreater(eventCreater);
	        
	        walletService.debitWalletAmount(eventCreatorId, withdrawAmount);
	    }

	    //8️ Validation: Both amount and voucher
	    if (dto.isSelectedAmount() && dto.isSelectedVouchers()) 
	    {
	        if (amount.compareTo(BigDecimal.ZERO) <= 0 && voucherAmount.compareTo(BigDecimal.ZERO) <= 0) 
	        {
	            throw new InvalidWithdrawalAmountException("Amount and Voucher must be greater than 0");
	        }
	        if (!withdrawAmount.equals(amount.add(voucherAmount)))
	        {
	            throw new InvalidWithdrawalAmountException("Amount + Voucher Amount should be equal to Withdraw Amount");
	        }
	        if (withdrawAmount.compareTo(totalBalance) > 0) 
	        {
	            throw new InsufficientWalletBalanceException("Insufficient Balance. Available Balance: " + totalBalance);
	        }

	        withdrawRequest.setWithDrawlAmount(withdrawAmount);
	        withdrawRequest.setSelectedAmount(true);
	        withdrawRequest.setSelectedVouchers(true);
	        withdrawRequest.setAmount(amount);
	        withdrawRequest.setVoucherAmount(voucherAmount);
	        withdrawRequest.setVoucherName(dto.getVoucherName());
	        withdrawRequest.setWithdrawlRequestStatus(WithdrawlRequestStatus.HALF_SUCCESS);
	        withdrawRequest.setCreatedAt(LocalDateTime.now());
	        withdrawRequest.setEventCreater(eventCreater);
	        
	        walletService.debitWalletAmount(eventCreatorId, withdrawAmount);
	        
	        
	    }

	    //9️ Save the withdrawal request
	    walletAmountWithdrawlRequestRepository.save(withdrawRequest);
	}

	
	


//	@Override
//	public Page<WithDrawlWalletAmountRequestResponseDTO> getAllWithdrawlWalletAmountRequests(int page, int size) 
//	{
//		Pageable pageable = PageRequest.of(page, size, Sort.by("walletWithdrawlRequestId").descending());
//		Page<WalletAmountWithdrawlRequest> data = walletAmountWithdrawlRequestRepository.findByWithdrawlRequestStatus(WithdrawlRequestStatus.PENDING, pageable);
//		Page<WithDrawlWalletAmountRequestResponseDTO> response = WithDrawlWalletAmountRequestResponseDTO.fromEntityPage(data);
//		return response;
//	}
	
	
	@Override
	public Page<WithDrawlWalletAmountRequestResponseDTO> getAllWithdrawlWalletAmountRequests(int page, int size) 
	{
	    Pageable pageable = PageRequest.of(page, size, Sort.by("walletWithdrawlRequestId").descending());
	    List<WithdrawlRequestStatus> statuses = Arrays.asList( WithdrawlRequestStatus.PENDING,WithdrawlRequestStatus.HALF_SUCCESS);
	    Page<WalletAmountWithdrawlRequest> data = walletAmountWithdrawlRequestRepository.findByWithdrawlRequestStatusIn(statuses, pageable);
	    Page<WithDrawlWalletAmountRequestResponseDTO> response = WithDrawlWalletAmountRequestResponseDTO.fromEntityPage(data); 
	    return response;
	}





//	@Override
//	@Transactional
//	public void updatewithdrawlTransactionAmountRequest(Long walletWithdrawlRequestId, WalletAmountWithdrawlRequestUpdateDTO dto)        
//	{
//	    // 1. Fetch request
//	    WalletAmountWithdrawlRequest request = walletAmountWithdrawlRequestRepository.findById(walletWithdrawlRequestId).orElseThrow(() -> new RuntimeException("Withdraw request not found"));
//	    // 2. Update request details
//	    if (dto.getTransactionId() != null) 
//	    {
//	        request.setTransactionId(dto.getTransactionId());
//	    }
//
//	    if (dto.getTransactionScreenShot() != null) 
//	    {
//	        request.setTransactionScreenShot(dto.getTransactionScreenShot());
//	    }
//
//	    if (dto.getWithdrawlRequestStatus() != null)
//	    {
//	        request.setWithdrawlRequestStatus(dto.getWithdrawlRequestStatus());
//	    }
//
//	    if (dto.getAdminClaimSettleWithdrawlRequestAmount() != null) 
//	    {
//	        request.setAdminClaimSettleWithdrawlRequestAmount(dto.getAdminClaimSettleWithdrawlRequestAmount());
//	    }
//
//	    // Set settlement time only when status changes to SUCCESS
//	    if (dto.getWithdrawlRequestStatus() == WithdrawlRequestStatus.SUCCESS)
//	    {
//	        request.setClaimSettleAt(LocalDateTime.now());
//	    }
//
//	    // 3. If SUCCESS → deduct wallet balance
//	    if (dto.getWithdrawlRequestStatus() == WithdrawlRequestStatus.SUCCESS) 
//	    {
//	        EventCreater eventCreater = request.getEventCreater();
//
//	        Wallet wallet = walletRepository.findByEventCreatorEventCreatorId(eventCreater.getEventCreatorId());
//	                
//
//	        BigDecimal withdrawAmount = request.getWithDrawlAmount();
//
//	        // Prevent negative balance
//	        if (wallet.getEventCreatorWalletBalanceAmount().compareTo(withdrawAmount) < 0)
//	        {
//	            throw new RuntimeException("Insufficient wallet balance");
//	        }
//
//	        // Deduct the amount
////	        wallet.setEventCreatorWalletBalanceAmount(wallet.getEventCreatorWalletBalanceAmount().subtract(withdrawAmount));
//
//	        walletRepository.save(wallet);
//	    }
//
//	    // 4. Save final request state
//	    walletAmountWithdrawlRequestRepository.save(request);
//	}
	
	
//	@Override
//	@Transactional
//	public void updatewithdrawlTransactionAmountRequest(Long walletWithdrawlRequestId, WalletAmountWithdrawlRequestUpdateDTO dto)       
//	{
//	    // 1. Fetch request
//	    WalletAmountWithdrawlRequest request = walletAmountWithdrawlRequestRepository.findById(walletWithdrawlRequestId)
//	    												.orElseThrow(() -> new InvalidRequestException("walletWithdrawlRequestId not found"));//400
//	            
//	    // 2. Validate settlement amount
//	    BigDecimal adminSettleAmount = dto.getAdminClaimSettleWithdrawlRequestAmount();
//	    if (adminSettleAmount == null || adminSettleAmount.compareTo(BigDecimal.ZERO) <= 0)
//	    {
//	        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Admin settlement amount must be greater than 0");          
//	    }
//
//	    // CASE–1 : Amount Only
//	    if (request.isSelectedAmount() && !request.isSelectedVouchers())
//	    {
//	    	BigDecimal amountOnly = request.getAmount();
//	        if (amountOnly == null) 
//	        {
//	            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Withdraw amount not found for this request");            
//	        }
//	        // Check: withdrawAmount == adminSettleAmount
//	        if (amountOnly.compareTo(adminSettleAmount) != 0)
//	        {
//	            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Admin settlement amount must be equal to Amount: " + amountOnly);           
//	        } 
//	        walletService.debitWalletAmount(request.getEventCreater().getEventCreatorId(), amountOnly);
//	    }
//
//	    // CASE–2 : Amount + Voucher
//	    if (request.isSelectedAmount() && request.isSelectedVouchers()) 
//	    {
//	        BigDecimal amountOnly = request.getAmount(); // only the AMOUNT part
//	        if (amountOnly == null) 
//	        {
//	            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Amount value not found for this request");           
//	        }
//	        // Check: amount == adminSettleAmount
//	        if (amountOnly.compareTo(adminSettleAmount) != 0) 
//	        {
//	            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Admin settlement amount must be equal to Amount: " + amountOnly);            
//	        } 
//	        walletService.debitWalletAmount(request.getEventCreater().getEventCreatorId(), amountOnly);
//	    }
//
//	    // 3. Perform normal updates
//	    if (dto.getTransactionId() != null) 
//	    {
//	        request.setTransactionId(dto.getTransactionId());
//	    }
//	    if (dto.getTransactionScreenShot() != null) 
//	    {
//	        request.setTransactionScreenShot(dto.getTransactionScreenShot());
//	    }
//	    request.setAdminClaimSettleWithdrawlRequestAmount(adminSettleAmount);
//	    request.setAmountlaimSettleAt(LocalDateTime.now());
//	    request.setWithdrawlRequestStatus(WithdrawlRequestStatus.SUCCESS);
//	    // 4. Save Request
//	    walletAmountWithdrawlRequestRepository.save(request);
//	}
	
	
//	@Override
//	@Transactional
//	public void updatewithdrawlTransactionAmountRequest(Long walletWithdrawlRequestId, WalletAmountWithdrawlRequestUpdateDTO dto)       
//	{
//	    // 1. Fetch request
//	    WalletAmountWithdrawlRequest request = walletAmountWithdrawlRequestRepository.findById(walletWithdrawlRequestId)
//	            												.orElseThrow(() -> new InvalidRequestException("walletWithdrawlRequestId not found"));//404
//
//	    // 2. Validate settlement amount
//	    BigDecimal adminSettleAmount = dto.getAdminClaimSettleWithdrawlRequestAmount();
//	    if (adminSettleAmount == null || adminSettleAmount.compareTo(BigDecimal.ZERO) <= 0)
//	    {
//	        throw new InvalidSettlementAmountException("Admin settlement amount must be equal to requested amount of Event creator");  //400        
//	    }
//
//	    // CASE–1 : Amount Only
//	    if (request.isSelectedAmount() && !request.isSelectedVouchers())
//	    {
//	        BigDecimal amountOnly = request.getAmount();
//	        if (amountOnly == null) 
//	        {
//	            throw new WithdrawAmountNotFoundException("Withdraw amount not found for this request"); //400           
//	        }
//	        // Check: withdrawAmount == adminSettleAmount
//	        if (amountOnly.compareTo(adminSettleAmount) != 0)
//	        {
//	            throw new InvalidSettlementAmountException("Admin settlement amount must be equal to Amount: " + amountOnly);           
//	        } 
//	        walletService.debitWalletAmount(request.getEventCreater().getEventCreatorId(), amountOnly);
//	    }
//
//	    // CASE–2 : Amount + Voucher
//	    if (request.isSelectedAmount() && request.isSelectedVouchers()) 
//	    {
//	        BigDecimal amountOnly = request.getAmount(); // only the AMOUNT part
//	        if (amountOnly == null) 
//	        {
//	            throw new WithdrawAmountNotFoundException("Amount value not found for this request");           
//	        }
//	        // Check: amount == adminSettleAmount
//	        if (amountOnly.compareTo(adminSettleAmount) != 0) 
//	        {
//	            throw new InvalidSettlementAmountException("Admin settlement amount must be equal to Amount: " + amountOnly);            
//	        } 
//	        walletService.debitWalletAmount(request.getEventCreater().getEventCreatorId(), amountOnly);
//	    }
//
//	    // 3. Perform normal updates
//	    if (dto.getTransactionId() != null) 
//	    {
//	        request.setTransactionId(dto.getTransactionId());
//	    }
//	    if (dto.getTransactionScreenShot() != null) 
//	    {
//	        request.setTransactionScreenShot(dto.getTransactionScreenShot());
//	    }
//	    request.setAdminClaimSettleWithdrawlRequestAmount(adminSettleAmount);
//	    request.setAmountclaimSettleAt(LocalDateTime.now());
//	    request.setWithdrawlRequestStatus(WithdrawlRequestStatus.SUCCESS);
//
//	    // 4. Save Request
//	    walletAmountWithdrawlRequestRepository.save(request);
//	}
	
	
//	@Override
//	@Transactional
//	public void updatewithdrawlTransactionAmountRequest(Long walletWithdrawlRequestId, WalletAmountWithdrawlRequestUpdateDTO dto)       
//	{
//	    // 1. Fetch request
//	    WalletAmountWithdrawlRequest request = walletAmountWithdrawlRequestRepository.findById(walletWithdrawlRequestId)
//	            												.orElseThrow(() -> new InvalidRequestException("walletWithdrawlRequestId not found"));//404
//
//	    // 2. Validate settlement amount
//	    BigDecimal adminSettleAmount = dto.getAdminClaimSettleWithdrawlRequestAmount();
//	    if (adminSettleAmount == null || adminSettleAmount.compareTo(BigDecimal.ZERO) <= 0)
//	    {
//	        throw new InvalidSettlementAmountException("Admin settlement amount must be equal to requested amount of Event creator");  //400        
//	    }
//
//	    if (!dto.isApproved())
//	    {	
//	    	walletService.updateWalletAmount(dto.getEventCreaterId(), request.getAmount());
//		} 
//	    else 
//	    {
//	    	if (dto.getTransactionId() != null) 
//	 	    {
//	 	        request.setTransactionId(dto.getTransactionId());
//	 	    }
//	 	    if (dto.getTransactionScreenShot() != null) 
//	 	    {
//	 	        request.setTransactionScreenShot(dto.getTransactionScreenShot());
//	 	    }
//	 	    request.setAdminClaimSettleWithdrawlRequestAmount(adminSettleAmount);
//	 	    request.setAmountclaimSettleAt(LocalDateTime.now());
//	 	    request.setWithdrawlRequestStatus(WithdrawlRequestStatus.SUCCESS);
//
//	 	    // 4. Save Request
//	 	    walletAmountWithdrawlRequestRepository.save(request);
//		}
   
//	}
	
	
	@Override
	@Transactional
	public void updatewithdrawlTransactionAmountRequest(Long walletWithdrawlRequestId, WalletAmountWithdrawlRequestUpdateDTO dto) 
	{
	    // 1. Fetch request
	    WalletAmountWithdrawlRequest request = walletAmountWithdrawlRequestRepository.findById(walletWithdrawlRequestId)
	            									.orElseThrow(() -> new InvalidRequestException("walletWithdrawlRequestId not found")); // 404

	    // 2. Validate settlement amount
	    BigDecimal adminSettleAmount = dto.getAdminClaimSettleWithdrawlRequestAmount();
	    if (adminSettleAmount == null || adminSettleAmount.compareTo(BigDecimal.ZERO) <= 0) 
	    {
	        throw new InvalidSettlementAmountException("Admin settlement amount must be greater than zero"); // 400
	    }
	    
	    // 3. Handle admin decline
	    if (!dto.isApproved())
	    {
	        // Example condition to throw exception before crediting back
	        if (request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) 
	        {
	            throw new WithdrawAmountNotFoundException("Withdraw amount not found or invalid for crediting back"); // 400
	        }

	        
	        request.setApproved(false);
	        request.setWithdrawlRequestStatus(WithdrawlRequestStatus.FAILED);
	        //reason for decline amount
	        request.setReasonForDeclineAmount(dto.getReasonForDeclineAmount());
	        walletAmountWithdrawlRequestRepository.save(request);
	        
	        // Credit back to wallet
	        walletService.updateWalletAmount(request.getEventCreater().getEventCreatorId(), request.getAmount());
	    } 
	    else 
	    { 
	    	BigDecimal amountOnly = request.getAmount();
		    if (amountOnly == null) 
		    {
		        throw new WithdrawAmountNotFoundException("Withdraw amount not found for this request");          
		    }
		    // Check: withdrawAmount == adminSettleAmount
		    if (amountOnly.compareTo(adminSettleAmount) != 0)
		    {
		        throw new InvalidSettlementAmountException("Admin settlement amount must be equal to withdrawl request Amount: " + amountOnly);           
		    } 
	    	
	    	
	    	// 4. Admin approved
	        if (dto.getTransactionId() != null) 
	        {
	            request.setTransactionId(dto.getTransactionId());
	        }
	        if (dto.getTransactionScreenShot() != null) 
	        {
	            request.setTransactionScreenShot(dto.getTransactionScreenShot());
	        }
	        request.setApproved(true);
	        request.setAdminClaimSettleWithdrawlRequestAmount(adminSettleAmount);
	        request.setAmountclaimSettleAt(LocalDateTime.now());
	        request.setWithdrawlRequestStatus(WithdrawlRequestStatus.SUCCESS);
	        request.setApproved(true);

	        walletAmountWithdrawlRequestRepository.save(request);
	    }
	}





//	@Override
//	public boolean newWalletAmountWithDrawlRequestPermission1(Long eventCreatorId) 
//	{
//		//Balance Amount of EventCreator
//		Wallet wallet = walletRepository.findByEventCreatorEventCreatorId(eventCreatorId);
//		BigDecimal eventCreatorWalletBalanceAmount = wallet.getEventCreatorWalletBalanceAmount();
//		
//		//Total withdraw request amount for PENDING + HALF_SUCCESS of EventCreator
//		BigDecimal totalWithdrawlRequestAmount = walletAmountWithdrawlRequestRepository.getTotalPendingAndHalfSuccessAmount(eventCreatorId,Arrays.asList(WithdrawlRequestStatus.PENDING, WithdrawlRequestStatus.HALF_SUCCESS));
//		 // 3. Null safety (avoid null pointer)
//	    if (totalWithdrawlRequestAmount == null)
//	    {
//	        totalWithdrawlRequestAmount = BigDecimal.ZERO;
//	    }
//
//	    // 4. Compare amounts
//	    // compareTo returns: 0 (equal), -1 (less), 1 (greater)
//	    if (eventCreatorWalletBalanceAmount.compareTo(totalWithdrawlRequestAmount) == 0)  
//	    {
//	        return true; // both amounts are equal
//	    } 
//	    else 
//	    {
//	        return false; // not equal
//	    })
//	}
	
	@Override
	public boolean newWalletAmountWithDrawlRequestPermission(Long eventCreatorId) 
	{
	    // 1. Get wallet balance
	    Wallet wallet = walletRepository.findByEventCreatorEventCreatorId(eventCreatorId);
	    BigDecimal eventCreatorWalletBalanceAmount = wallet.getEventCreatorWalletBalanceAmount();

	    // 2. Get pending + half-success withdraw request total
	    BigDecimal totalWithdrawlRequestAmount =  walletAmountWithdrawlRequestRepository.getTotalPendingAndHalfSuccessAmount(eventCreatorId,Arrays.asList(WithdrawlRequestStatus.PENDING, WithdrawlRequestStatus.HALF_SUCCESS));
	           
	    // 3. Null safety
	    if (totalWithdrawlRequestAmount == null)
	    {
	        totalWithdrawlRequestAmount = BigDecimal.ZERO;
	    }

	    // 4. Compare wallet balance vs withdraw request amount
	    //return eventCreatorWalletBalanceAmount.compareTo(totalWithdrawlRequestAmount) == 0;
	    if (eventCreatorWalletBalanceAmount.compareTo(totalWithdrawlRequestAmount) == 0)  
		{
		        return true; // both amounts are equal
		} 
		else 
		{
		        return false; // not equal
		}
	}



	
}
