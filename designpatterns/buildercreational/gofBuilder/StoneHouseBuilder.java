package com.example.interview.designpatterns.buildercreational.gofBuilder;

// ==========================================
// 3. CONCRETE BUILDERS (Assembling complex fields)
// ==========================================
class StoneHouseBuilder implements ComplexHouseBuilder {
    private StoneHouse stoneHouse = new StoneHouse();

    @Override
    public void buildFoundation() {
        stoneHouse.foundation = "Stone style foundation";
    }

    @Override
    public void buildStructure() {
        stoneHouse.frame = "Stone frame";
        stoneHouse.securityFeatures.add("Canon installed");
    }

    @Override
    public void buildRoof() {
        stoneHouse.roof = "Stone roof";
    }

    @Override
    public void installUtilities() {
        stoneHouse.utilities.heatingType = "Geothermal Underfloor";
        stoneHouse.utilities.electricalGridActive = true;
        stoneHouse.utilities.plumbingConnected = true;
    }

    public StoneHouse getResult() {
        StoneHouse completed = this.stoneHouse;
        this.stoneHouse = new StoneHouse(); // Reset
        return completed;
    }
}
