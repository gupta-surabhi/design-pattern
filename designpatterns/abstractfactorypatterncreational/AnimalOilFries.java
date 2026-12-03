package com.example.interview.designpatterns.abstractfactorypatterncreational;

public class AnimalOilFries implements Fries {
    @Override
    public void cook() {
        System.out.println("Cooking fries in Animal Oil");
    }
}
