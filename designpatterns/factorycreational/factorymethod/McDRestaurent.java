package com.example.interview.designpatterns.factorycreational.factorymethod;

public class McDRestaurent extends Restaurant {
    protected Burger getBurger() {
        return new VegBurger();
    }
}
