package com.example.interview.designpatterns.factorycreational.factorymethod;

/*
* Creator/Factory of the object at run time
* Factory Method Pattern = Object creation is delegated to subclasses
* - Relies on inheritance and polymorphism, thus decides the obj creation on runtime.
* - Creator class (like Restaurant) declares abstract object(Buger type) creation method.
* - It delegates obj creation to subclass.
* - Thus, on addition of any new type ll require the creation of new subclass
*   that ll create new type of object.
* - Hence, open/close principle is preserved.
* - Restaurant is decided on run time and hence client does not know the actual cooking method
*   -> KFCRestaurant (creates meat burger)
*   -> McDRestaurent(creates veg burger);
*   -> If VeganRestaurant opens then new subclass class of it
*      and Vegan buger will be created without touching existing.
*   -> Hence, open close principle is presrved.
*/
public abstract class Restaurant {

    protected abstract Burger getBurger();

    public void orderBurger() {
        //Factory Method = who ll create the object
        Burger b = getBurger();
        //Strategy pattern = what behavior it ll execute;
        b.cook();
        System.out.println("Served!!");
    }
}
