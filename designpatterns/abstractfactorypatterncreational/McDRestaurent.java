package com.example.interview.designpatterns.abstractfactorypatterncreational;

public class McDRestaurent implements Restaurant {
    @Override
    public Burger getBurger() {
        return new VegBurger();
    }

    @Override
    public Fries getFries() {
        return new VegOilFries();
    }
}
