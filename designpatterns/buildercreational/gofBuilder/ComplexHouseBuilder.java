package com.example.interview.designpatterns.buildercreational.gofBuilder;

// ==========================================
// 2. THE BUILDER INTERFACE (The uniform construction steps)
// ==========================================
interface ComplexHouseBuilder {
    void buildFoundation();

    void buildStructure();

    void buildRoof();

    void installUtilities();
}
