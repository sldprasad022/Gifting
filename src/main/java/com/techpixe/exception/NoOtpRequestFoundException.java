package com.techpixe.exception;

public class NoOtpRequestFoundException extends RuntimeException
{
	public NoOtpRequestFoundException(String message)
	{
		super(message);
	}
}
