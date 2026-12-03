package com.example.interview.designpatterns.abstractfactorypatterncreational;

public class KFCRestaurant implements Restaurant {
    @Override
    public Burger getBurger() {
        return new MeatBurger();
    }

    @Override
    public Fries getFries() {
        return new AnimalOilFries();
    }
}
