package com.example.interview.designpatterns.factorycreational;

public class Upi implements Payment {

    @Override
    public void pay() {
        System.out.println("Upi payment");
    }
}