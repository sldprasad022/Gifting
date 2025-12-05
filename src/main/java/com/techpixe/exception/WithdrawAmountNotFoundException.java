package com.techpixe.exception;

public class WithdrawAmountNotFoundException extends RuntimeException 
{
    public WithdrawAmountNotFoundException(String message) 
    {
        super(message);
    }
}