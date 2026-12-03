package com.example.interview.designpatterns.factorycreational;

public class Card implements Payment {

    @Override
    public void pay() {
        System.out.println("Card payment");
    }
}