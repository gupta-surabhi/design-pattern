package com.example.interview.designpatterns.factorycreational.factorymethod;

import com.example.interview.designpatterns.factorycreational.Payment;
import com.example.interview.designpatterns.factorycreational.Wallet;

public class WalletPaymentFactory extends PaymentFactory {
    @Override
    public Payment choosePaymentMethod() {
        return new Wallet();
    }
}
