package com.example.order.exception;

public class OrderProcessingException extends RuntimeException{
    private String errorCode;
    private int status;

    public OrderProcessingException(String message, String errorCode, int status) {
        super(message);
        this.errorCode = errorCode;
        this.status = status;
    }
}
