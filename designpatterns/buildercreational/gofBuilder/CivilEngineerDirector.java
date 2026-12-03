package com.example.interview.designpatterns.buildercreational.gofBuilder;

// ==========================================
// 4. THE DIRECTOR
// ==========================================
class CivilEngineerDirector {
    // The algorithm is complex: ordering matters.
    // Utilities cannot be installed before the structure, etc.
    public void buildHouse(ComplexHouseBuilder builder) {
        builder.buildFoundation();
        builder.buildStructure();
        builder.buildRoof();
        builder.installUtilities();
    }
}
