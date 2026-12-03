package com.example.interview.designpatterns.factorycreational.factorymethod;

public class VegBurger implements Burger {
    @Override
    public void cook() {
        System.out.println("Cooking veg burger");
    }
}
