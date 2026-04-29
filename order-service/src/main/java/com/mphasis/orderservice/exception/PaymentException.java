package com.mphasis.orderservice.exception;

public class PaymentException extends BaseException {
    public PaymentException(String message) {
        super(message, "PAYMENT_ERROR", 400);
    }
}
