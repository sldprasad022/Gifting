package com.techpixe.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.techpixe.enums.WithdrawlRequestStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class WalletAmountWithdrawlRequest 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long walletWithdrawlRequestId;
	
	//total withdrawl amount
	private BigDecimal withDrawlAmount;
	
	private boolean isSelectedAmount;
	
	private boolean isSelectedVouchers;
	
	private BigDecimal amount;
	
	private BigDecimal voucherAmount;
	
	private String voucherName;
	
	@Enumerated(EnumType.STRING)
	private WithdrawlRequestStatus withdrawlRequestStatus;
	
	private LocalDateTime createdAt;
	
	
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="event_creator_id")
	@JsonBackReference
	private EventCreater eventCreater;
	
	//
	private String transactionId;
	
	@Lob
	@Column(name="transactionScreenShot", columnDefinition = "longblob")
	private byte[] transactionScreenShot;
	
	//admin cash withdrawl request settlement time
	private LocalDateTime amountclaimSettleAt;
	
	private BigDecimal adminClaimSettleWithdrawlRequestAmount;
	
	private boolean isApproved;
	
	private String reasonForDeclineAmount;
	
}
