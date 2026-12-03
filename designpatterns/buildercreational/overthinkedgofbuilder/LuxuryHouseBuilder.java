package com.example.interview.designpatterns.buildercreational.overthinkedgofbuilder;

public class LuxuryHouseBuilder implements HouseBuilder {

    private House house = new House();

    @Override
    public LuxuryHouseBuilder buildWalls() {
        house.setWalls(true);
        System.out.println("Built walls");
        return this;
    }

    @Override
    public LuxuryHouseBuilder buildRoof() {
        house.setRoof(true);
        System.out.println("Built roof");
        return this;
    }

    @Override
    public LuxuryHouseBuilder buildFoundation() {
        house.setFoundation(true);
        System.out.println("Built foundation");
        return this;
    }

    public LuxuryHouseBuilder buildGarden() {
        house.setGarden(true);
        System.out.println("Built garden");
        return this;
    }

    public LuxuryHouseBuilder buildPool() {
        house.setPool(true);
        System.out.println("Built pool");
        return this;
    }

    @Override
    public House build() {
        return house;
    }
}
