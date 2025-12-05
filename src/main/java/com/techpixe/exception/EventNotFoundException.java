package com.techpixe.exception;

public class EventNotFoundException extends RuntimeException
{
	public EventNotFoundException(String message)
	{
		super(message);
	}
}
