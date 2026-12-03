package com.example.interview.designpatterns.buildercreational.gofBuilder;

class BasicHouse {
    public String foundation;
    public String frame;
    public String roof;
    public UtilitySystem utilities = new UtilitySystem();
    public boolean rainwaterHarvestingInstalled = false;

    public void displayCabinInfo() {
        System.out.println("=== ECO TIMBER CABIN SPECIFICATIONS ===");
        System.out.println("Foundation: " + foundation);
        System.out.println("Structure: " + frame);
        System.out.println("Roofing: " + roof);
        System.out.println("Rainwater System: " + (rainwaterHarvestingInstalled ? "Active" : "None"));
        System.out.println("Plumbing Status: " + (utilities.plumbingConnected ? "Off-grid Composting" : "Standard"));
    }
}
