package com.example.interview.designpatterns.buildercreational.overthinkedgofbuilder;

public class BasicHouseBuilder implements HouseBuilder {

    private final House house = new House();

    @Override
    public BasicHouseBuilder buildWalls() {
        house.setWalls(true);
        System.out.println("Built walls");
        return this;
    }

    @Override
    public BasicHouseBuilder buildRoof() {
        house.setRoof(true);
        System.out.println("Built roof");
        return this;
    }

    @Override
    public BasicHouseBuilder buildFoundation() {
        house.setFoundation(true);
        System.out.println("Built foundation");
        return this;
    }

    @Override
    public HouseBuilder buildPool() {
        house.setPool(false);
        return this;
    }

    @Override
    public HouseBuilder buildGarden() {
        house.setGarden(false);
        return this;
    }

    @Override
    public House build() {
        return house;
    }
}
