package com.example.interview.designpatterns.factorycreational.factorymethod;

import com.example.interview.designpatterns.factorycreational.Payment;
import com.example.interview.designpatterns.factorycreational.Upi;

public class UPIPaymentFactory extends PaymentFactory {
    @Override
    public Payment choosePaymentMethod() {
        return new Upi();
    }
}
