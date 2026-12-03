package com.example.interview.designpatterns.buildercreational.fluentbuilderForHouse;

public class HouseDirector {

    public House buildLuxuryHouse() {
        return House.builder()
                .foundation("Premium Concrete")
                .walls("Italian Marble")
                .roof("Luxury Roof")
                .garage(true)
                .garden(true)
                .pool(true)
                .build();
    }

    public House buildBasicHouse() {
        return House.builder()
                .foundation("Concrete")
                .walls("Brick")
                .roof("Steel")
                .garage(false)
                .garden(false)
                .pool(false)
                .build();
    }
}