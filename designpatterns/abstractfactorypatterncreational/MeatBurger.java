package com.example.interview.designpatterns.abstractfactorypatterncreational;

public class MeatBurger implements Burger {
    @Override
    public void cook() {
        System.out.println("Cooking meat burger");
    }
}
