package com.techpixe.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WalletAmountWithdrawlRequestDTO 
{
	@NotNull(message = "Withdraw amount is required")
    @Positive(message = "Withdraw amount must be greater than 0")
	private Double withDrawlAmount;
	
	private boolean isSelectedAmount;
	
	private boolean isSelectedVouchers;
	
	@NotNull(message = "Amount cannot be null")
    @Min(value = 0, message = "Amount cannot be negative")
	private Double amount;
	
	@NotNull(message = "Voucher amount cannot be null")
    @Min(value = 0, message = "Voucher amount cannot be negative")
	private Double voucherAmount;
	
	private String voucherName;
	
	@NotNull(message = "Event Creator ID is required")
	private Long eventCreatorId;
}
