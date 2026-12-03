package com.example.interview.designpatterns.abstractfactorypatterncreational;

/*
 * Abstract Factory Pattern: Which family of products should be created together?
 * Composition - Factory object is used by a client
 * FoodCourtClientService = client = selects the factory to that ll create the product's family.
 * Restaurant = Abstract Factory = Defines methods for creating a family of related products.
   Concrete factories decide which concrete products belong to that family.
 * FoodCourtClientServiceC Client
 * Restaurant -> Abstract Factory
 * McDRestaurent/KFCRestaurant -> Concrete Factory
 * Burger/Fries -> Abstract Products
 * VegBurger/MeatBurger -> Concrete Products A
 * VegOilFries/AnimalOilFries -> Concrete Products B
 *
 * Abstract Factory (composition) vs Factory Method (inheritance) :
 * The design is pure Abstract Factory as Restaurant is now an interface with getBurger() and getFries(),
 * If move orderMeal() back into Restaurant and let subclasses decide product creation through overridden methods
 * then it starts drifting back toward Factory Method + Template Method.
 * That's the key boundary between the two patterns.
 */
public class FoodCourtClientService {

    private final Restaurant restaurant;

    //Factory composition:
    //Factory passed will decide which family of products should be created together?
    public FoodCourtClientService(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public void orderMeal() {
        Burger burger = restaurant.getBurger();
        Fries fries = restaurant.getFries();

        burger.cook();
        fries.cook();
        System.out.println("Served!!");
    }
    public static void main() {
        FoodCourtClientService fcs1 = new FoodCourtClientService(new McDRestaurent());
        fcs1.orderMeal();
        FoodCourtClientService fcs2 = new FoodCourtClientService(new KFCRestaurant());
        fcs2.orderMeal();
    }
}
