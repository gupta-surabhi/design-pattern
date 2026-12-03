package com.example.interview.designpatterns.buildercreational.overthinkedgofbuilder;

public class HouseDirector {

    //Required implementation order
    public House construct(HouseBuilder builder) {
        builder.buildFoundation();
        builder.buildWalls();
        builder.buildRoof();
        return builder.build();
    }
}
