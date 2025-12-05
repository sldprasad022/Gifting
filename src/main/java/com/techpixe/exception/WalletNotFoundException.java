package com.techpixe.exception;

public class WalletNotFoundException extends RuntimeException
{
	public WalletNotFoundException(String message)
	{
		super(message);
	}
}
