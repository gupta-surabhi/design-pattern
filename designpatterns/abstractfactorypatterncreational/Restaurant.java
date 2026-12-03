package com.example.interview.designpatterns.abstractfactorypatterncreational;

/*
* Creator/Factory of the object family at run time
* Factory Method Pattern = Object family creation is delegated to subclasses
* - Relies on inheritance and polymorphism, thus decides the obj creation on runtime.
* - Creator class (like Restaurant) declares abstract objects(Buger and fries type) creation method.
* - It delegates obj family creation to subclass.
* - Thus, on addition of any new type ll require the creation of new subclass
*   that ll create new type of object.
* - Hence, open/close principle is preserved.
* - Restaurant is decided on run time and hence client does not know the actual cooking method
*   -> KFCRestaurant (creates meat burger and animal oil fries)
*   -> McDRestaurent(creates veg burger and veg oil fries);
*   -> If VeganRestaurant opens then new subclass class of it
*      and Vegan buger and different fries will be created without touching existing.
*   -> Hence, open close principle is presrved.
*/
public interface Restaurant {

    //Abstract Factory Method to create the object family.
    public Burger getBurger();
    public Fries getFries();
}
