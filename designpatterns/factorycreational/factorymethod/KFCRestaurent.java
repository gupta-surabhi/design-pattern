package com.example.interview.designpatterns.factorycreational.factorymethod;

public class KFCRestaurent extends Restaurant {
    protected Burger getBurger() {
        return new MeatBurger();
    }
}
