package com.techpixe.serviceImpl;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.techpixe.dto.WalletAmountDTORecord;
import com.techpixe.entity.EventCreater;
import com.techpixe.entity.Wallet;
import com.techpixe.exception.InsufficientWalletBalanceException;
import com.techpixe.exception.UserNotFoundException;
import com.techpixe.repository.EventCreatorRepository;
import com.techpixe.repository.WalletRepository;
import com.techpixe.service.WalletService;

@Service
public class WalletServiceImpl implements WalletService
{
	@Autowired
	private EventCreatorRepository eventCreatorRepository;
	
	@Autowired
	private WalletRepository walletRepository;
	
	public void updateWalletAmount(Long eventCreatorId, BigDecimal amount) 
	{
	    // Fetch event creator
	    EventCreater eventCreator = eventCreatorRepository.findById(eventCreatorId)
	            .orElseThrow(() -> new UserNotFoundException("Event Creator not found"));

	    // Fetch wallet linked to event creator
	    Wallet wallet = walletRepository.findByEventCreatorEventCreatorId(eventCreatorId);

	    if (wallet == null) 
	    {
	        // Should not happen, but added for safety
	        wallet = new Wallet();
	        wallet.setEventCreator(eventCreator);
	        wallet.setEventCreatorWalletBalanceAmount(BigDecimal.ZERO);
	        wallet.setCreatedAt(LocalDateTime.now());
	    }

	    // Add amount to wallet
	    wallet.setEventCreatorWalletBalanceAmount(wallet.getEventCreatorWalletBalanceAmount().add(amount));
	    wallet.setUpdatedAt(LocalDateTime.now());

	    // Save updated wallet
	    walletRepository.save(wallet);
	}
	
	
	@Override
	public void debitWalletAmount(Long eventCreatorId, BigDecimal amount) 
	{
	    // Fetch event creator
	    EventCreater eventCreator = eventCreatorRepository.findById(eventCreatorId)
	            .orElseThrow(() -> new UserNotFoundException("Event Creator not found"));

	    Wallet wallet = walletRepository.findByEventCreatorEventCreatorId(eventCreatorId);

	    if (wallet == null) 
	    {
	        throw new UserNotFoundException("Wallet not found for this Event Creator");
	    }

	    BigDecimal currentBalance = wallet.getEventCreatorWalletBalanceAmount();

	    if (wallet.getEventCreatorWalletBalanceAmount().compareTo(amount) < 0) 
	    {
	        throw new InsufficientWalletBalanceException("Insufficient balance. Available: " +wallet.getEventCreatorWalletBalanceAmount() + ", Required: " + amount);
	                
	    }

	    wallet.setEventCreatorWalletBalanceAmount( wallet.getEventCreatorWalletBalanceAmount().subtract(amount));
	       
	    wallet.setUpdatedAt(LocalDateTime.now());

	    walletRepository.save(wallet);
	}

	
	

	@Override
	public WalletAmountDTORecord getWalletAmount(Long eventCreatorId) 
	{
		EventCreater eventCreater = eventCreatorRepository.findById(eventCreatorId).orElseThrow(()-> new UserNotFoundException("Event Creator is not found"));
		Wallet wallet = walletRepository.findByEventCreatorEventCreatorId(eventCreatorId);
		WalletAmountDTORecord data = WalletAmountDTORecord.fromEntity(wallet);
		return data;	
	}

}
