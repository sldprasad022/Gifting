package com.techpixe.exception;

public class InvalidSettlementAmountException extends RuntimeException 
{
    public InvalidSettlementAmountException(String message) 
    {
        super(message);
    }
}
