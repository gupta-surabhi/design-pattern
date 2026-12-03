package com.example.interview.designpatterns.buildercreational.gofBuilder;

import java.util.ArrayList;
import java.util.List;

// ==========================================
// 1. THE COMPLEX PRODUCTS
// ==========================================
// Notice that StoneFortress and EcoCabin are complex objects with entirely
// different internal fields, matching the GoF rule that products don't need a common interface.
class StoneHouse {
    public String foundation;
    public String frame;
    public String roof;
    public UtilitySystem utilities = new UtilitySystem();
    public List<String> securityFeatures = new ArrayList<>();

    public void printSpecs() {
        System.out.println("=== STONE FORTRESS SPECIFICATIONS ===");
        System.out.println("Foundation: " + foundation);
        System.out.println("Structure: " + frame);
        System.out.println("Roofing: " + roof);
        System.out.println("HVAC/Utilities: " + utilities.heatingType + " | Grid Active: " + utilities.electricalGridActive);
        System.out.println("Security: " + String.join(", ", securityFeatures));
    }
}
