package com.techpixe.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.techpixe.entity.EventCreater;
import com.techpixe.enums.WithdrawlRequestStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WalletAmountWithdrawlRequestUpdateDTO 
{
	private Long eventCreaterId;
	
	private Long walletWithdrawlRequestId;
	
	private String transactionId;
	
    private byte[] transactionScreenShot;
    
    private WithdrawlRequestStatus withdrawlRequestStatus;
    
    private BigDecimal adminClaimSettleWithdrawlRequestAmount;
    
    private LocalDateTime amountClaimSettleAt;
    
    private boolean isApproved;
    
    private String reasonForDeclineAmount;
}
