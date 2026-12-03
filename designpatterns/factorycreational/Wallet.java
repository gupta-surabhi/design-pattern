package com.example.interview.designpatterns.factorycreational;

public class Wallet implements Payment {

    @Override
    public void pay() {
        System.out.println("Wallet payment");
    }
}