package com.techpixe.exception;

public class LinkExpiredException extends RuntimeException
{
	public LinkExpiredException(String message)
	{
		super(message);
	}
}
