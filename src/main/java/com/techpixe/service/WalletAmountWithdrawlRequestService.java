package com.techpixe.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.techpixe.dto.WalletAmountWithdrawlRequestDTO;
import com.techpixe.dto.WalletAmountWithdrawlRequestUpdateDTO;
import com.techpixe.dto.WithDrawlWalletAmountRequestResponseDTO;

public interface WalletAmountWithdrawlRequestService 
{
	public void createWithdrawlRequest(Long eventCreatorId, WalletAmountWithdrawlRequestDTO walletAmountWithdrawlRequestDTO);
	
	Page<WithDrawlWalletAmountRequestResponseDTO> getAllWithdrawlWalletAmountRequests(int page, int size);
	
	public void updatewithdrawlTransactionAmountRequest(Long walletWithdrawlRequestId, WalletAmountWithdrawlRequestUpdateDTO walletAmountWithdrawlRequestUpdateDTO);
	
	public boolean newWalletAmountWithDrawlRequestPermission(Long eventCreatorId);
}
