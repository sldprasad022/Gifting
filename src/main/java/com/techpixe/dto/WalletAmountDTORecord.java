package com.techpixe.dto;

import java.math.BigDecimal;

import com.techpixe.entity.Wallet;

public record WalletAmountDTORecord(Long walletId,BigDecimal eventCreatorWalletBalanceAmount,Long eventCreatorId) 
{
	public static WalletAmountDTORecord fromEntity(Wallet wallet)
	{
		return new WalletAmountDTORecord(wallet.getWalletId(),wallet.getEventCreatorWalletBalanceAmount(),wallet.getEventCreator().getEventCreatorId());
	}
}
