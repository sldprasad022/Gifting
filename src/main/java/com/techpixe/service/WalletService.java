package com.techpixe.service;

import java.math.BigDecimal;

import com.techpixe.dto.WalletAmountDTORecord;

public interface WalletService 
{
	public void updateWalletAmount(Long eventCreatorId, BigDecimal amount);
	
	public void debitWalletAmount(Long eventCreatorId, BigDecimal amount);
	
	public WalletAmountDTORecord getWalletAmount(Long eventCreatorId);
	
}
