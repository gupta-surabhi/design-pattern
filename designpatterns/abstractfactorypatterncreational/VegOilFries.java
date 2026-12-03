package com.example.interview.designpatterns.abstractfactorypatterncreational;

public class VegOilFries implements Fries {
    @Override
    public void cook() {
        System.out.println("Cooking fries in Vegetable Oil");
    }
}
