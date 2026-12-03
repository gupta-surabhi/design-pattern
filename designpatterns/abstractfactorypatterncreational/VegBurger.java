package com.example.interview.designpatterns.abstractfactorypatterncreational;

public class VegBurger implements Burger {
    @Override
    public void cook() {
        System.out.println("Cooking veg burger");
    }
}
