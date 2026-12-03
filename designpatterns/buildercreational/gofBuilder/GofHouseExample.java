package com.example.interview.designpatterns.buildercreational.gofBuilder;

// ==========================================
// 5. CLIENT CODE
// ==========================================
public class GofHouseExample {
    /*
    * Perfect example of GOF builder.
    * House could have lots of param and different constructor as per need.
    * Builder is initiating complex object with different representation (Eco/Stone).
    * Director is necessary as sequence matter.
    * */
    public static void main(String[] args) {
        CivilEngineerDirector civilEngineerDirector = new CivilEngineerDirector();

        // Build the Stone Fortress representation
        StoneHouseBuilder stoneHouseBuilder = new StoneHouseBuilder();
        civilEngineerDirector.buildHouse(stoneHouseBuilder);
        StoneHouse fortress = stoneHouseBuilder.getResult();
        fortress.printSpecs();

        System.out.println("\n");

        // Build the Eco Cabin representation using the exact same step order
        BasicHouseBuilder cabinBuilder = new BasicHouseBuilder();
        civilEngineerDirector.buildHouse(cabinBuilder);
        BasicHouse cabin = cabinBuilder.getResult();
        cabin.displayCabinInfo();
    }
}
