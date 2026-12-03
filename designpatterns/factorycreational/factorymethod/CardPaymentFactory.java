package com.example.interview.designpatterns.factorycreational.factorymethod;

import com.example.interview.designpatterns.factorycreational.Card;
import com.example.interview.designpatterns.factorycreational.Payment;

public class CardPaymentFactory extends PaymentFactory {
    @Override
    public Payment choosePaymentMethod() {
        return new Card();
    }
}
