package com.example.interview.designpatterns.buildercreational.overthinkedgofbuilder;


public class House {

    private boolean foundation;
    private boolean walls;
    private boolean roof;
    private boolean garden;
    private boolean pool;
    private boolean theater;

    public boolean getFoundation() {
        return foundation;
    }

    public void setFoundation(boolean foundation) {
        this.foundation = foundation;
    }

    public boolean getWalls() {
        return walls;
    }

    public void setWalls(boolean walls) {
        this.walls = walls;
    }

    public boolean getRoof() {
        return roof;
    }

    public void setRoof(boolean roof) {
        this.roof = roof;
    }

    public boolean getGarden() {
        return garden;
    }

    public void setGarden(boolean garden) {
        this.garden = garden;
    }

    public boolean getPool() {
        return pool;
    }

    public void setPool(boolean pool) {
        this.pool = pool;
    }

    public boolean getTheater() {
        return theater;
    }

    public void setTheater(boolean theater) {
        this.theater = theater;
    }
}
