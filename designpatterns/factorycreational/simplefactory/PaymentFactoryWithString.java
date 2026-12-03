package com.example.interview.designpatterns.factorycreational.simplefactory;

import com.example.interview.designpatterns.factorycreational.Card;
import com.example.interview.designpatterns.factorycreational.Payment;
import com.example.interview.designpatterns.factorycreational.Upi;
import com.example.interview.designpatterns.factorycreational.Wallet;

public final class PaymentFactoryWithString {

    private PaymentFactoryWithString() {}

    public static Payment register(String type) {
        return switch (type) {
            case "CARD" -> new Card();
            case "UPI" -> new Upi();
            case "WALLET" -> new Wallet();
            default -> throw new RuntimeException("Payment type is not supported");
        };
    }
}