package com.techpixe.exception;

public class PaymentVerificationFailedException extends RuntimeException
{
	public PaymentVerificationFailedException(String message)
	{
		super(message);
	}
}
