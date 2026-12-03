package com.example.interview.designpatterns.factorycreational.factorymethod;

import com.example.interview.designpatterns.factorycreational.Payment;

public abstract class PaymentFactory {
    public abstract Payment choosePaymentMethod();
}
