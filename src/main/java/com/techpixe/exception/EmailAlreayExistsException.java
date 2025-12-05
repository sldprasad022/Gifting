package com.techpixe.exception;

public class EmailAlreayExistsException extends RuntimeException
{
	public EmailAlreayExistsException(String message)
	{
		super(message);
	}
}
