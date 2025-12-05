package com.techpixe.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import com.techpixe.entity.WalletAmountWithdrawlRequest;
import com.techpixe.enums.WithdrawlRequestStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WithDrawlWalletAmountRequestResponseDTO 
{
	private Long walletWithdrawlRequestId;
	
	private Long eventCreatorId;
	
	//total withdrawl amount
	private BigDecimal withDrawlAmount;
	
	private boolean isSelectedAmount;
	
	private boolean isSelectedVouchers;
	
	private BigDecimal amount;
	
	private BigDecimal voucherAmount;
	
	private String voucherName;
	
	private WithdrawlRequestStatus withdrawlRequestStatus;
	
	private LocalDateTime createdAt;

	public static WithDrawlWalletAmountRequestResponseDTO fromEntity(WalletAmountWithdrawlRequest walletAmountWithdrawlRequest)
	{
		return new WithDrawlWalletAmountRequestResponseDTO(walletAmountWithdrawlRequest.getWalletWithdrawlRequestId(),walletAmountWithdrawlRequest.getEventCreater().getEventCreatorId(),
				walletAmountWithdrawlRequest.getWithDrawlAmount(),walletAmountWithdrawlRequest.isSelectedAmount(),
				walletAmountWithdrawlRequest.isSelectedVouchers(),walletAmountWithdrawlRequest.getAmount(),walletAmountWithdrawlRequest.getVoucherAmount(),
				walletAmountWithdrawlRequest.getVoucherName(),walletAmountWithdrawlRequest.getWithdrawlRequestStatus(),
				walletAmountWithdrawlRequest.getCreatedAt());
	}
	
	public static Page<WithDrawlWalletAmountRequestResponseDTO> fromEntityPage(Page<WalletAmountWithdrawlRequest> walletAmountWithdrawlRequestPage)
	{
		List<WithDrawlWalletAmountRequestResponseDTO> data = walletAmountWithdrawlRequestPage.getContent()
																		.stream()
																		.map(WithDrawlWalletAmountRequestResponseDTO::fromEntity)
																		.collect(Collectors.toList());
		
		return new PageImpl<>(data, walletAmountWithdrawlRequestPage.getPageable(), walletAmountWithdrawlRequestPage.getTotalElements());
	}
	
	
	
	
}
