package com.example.interview.designpatterns.buildercreational.gofBuilder;

class BasicHouseBuilder implements ComplexHouseBuilder {
    private BasicHouse basicHouse = new BasicHouse();

    @Override
    public void buildFoundation() {
        basicHouse.foundation = "Metal style Foundation";
    }

    @Override
    public void buildStructure() {
        basicHouse.frame = "Metal frame";
    }

    @Override
    public void buildRoof() {
        basicHouse.roof = "Marble floor";
    }

    @Override
    public void installUtilities() {
        basicHouse.utilities.heatingType = "Wood-burning Stove";
        basicHouse.utilities.electricalGridActive = false; // Off-grid solar instead
        basicHouse.utilities.plumbingConnected = true;
        basicHouse.rainwaterHarvestingInstalled = false;
    }

    public BasicHouse getResult() {
        BasicHouse completed = this.basicHouse;
        this.basicHouse = new BasicHouse(); // Reset
        return completed;
    }
}
