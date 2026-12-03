package com.example.interview.designpatterns.factorycreational.factorymethod;

public class MeatBurger implements Burger {
    @Override
    public void cook() {
        System.out.println("Cooking meat burger");
    }
}
