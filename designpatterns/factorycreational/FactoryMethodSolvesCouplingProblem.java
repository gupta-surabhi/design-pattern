package com.example.interview.designpatterns.factorycreational;


/*
* Factory Method Pattern = Who ll create object?
* Problem: when we have multiple type/form of an object/Product?
* Without factory client knows:
* Which implementation to create and Which constructor to call.
* this is tight coupling and not good abstraction and encapsulation.
* Example: Payment type -> UPI, CARD, WALLET etc.
* Client code would need to be modified if we change any implementation class.
* With FACTORY - factory decides which obj to give
* on the basis of the string/type (little less coupling)
*
* Solution/Types:
* 1. Simple Factory = centralized class or utility method that construct all the available objects.
* - (often using switch-case, if-else, or an enum) that instantiates and returns a concrete object based on arguments passed to it.
* - It centralizes creation.
* - violates the Open/Closed Principle = any new addition must not modify the already tested code.
* - Hence, violates because on addition of a new type is added, the factory code must be modified.
* - Limitation = typo, code compiles, prob occurs at runtime.
*
* 2. Factory Method Pattern = Which subclass will construct the object.
* - Relies on inheritance and polymorphism, thus decides the obj creation on runtime.
* - It encapsulates object creation logic in the subclasses.
* - It is a combination on Factory + Strategy pattern.
*   where abstract method decides which subclass (Factory) will create which object
*   and then the created object decides which behavior to execute (Strategy)
* - Creator class (like Restaurant) declares abstract method to construct object (Buger type).
* - Open-Close-Principle is preserved as the creator delegates obj creation/construction to its subclass.
*   Thus, on addition of any new type ll require the creation of new subclass that ll create new type of object.
* - Abstract Creator = Restaurant
    -> Concrete Creators/Factory = KFCRestaurant (creates meat burger), McDRestaurent (creates veg burger);
    then type of Product = Burger decide how to cook the burger (strategy = behavior) = veg or meat burger.
* - These factory method should not be accessible to the clients if we have the template method in the creator.
    Thus, client should always be in the different package.
    Template method = orderBurger() -> calls Factory Method = r.getAvailableBurger();
*
* Note:
  - Abstract Factory Pattern = What family of related products needs to be created together?
    where the Abstract Factory class will have multiple factories to create multiple related product.
  - Strategy Pattern = How the task ll be done?
  - Template Method Pattern = In what steps/order will the task be done?In what steps / order will the task be done?
*
* Spring boot combines Factory, DI, Registry, and Strategy patterns to create and wire beans dynamically.
* */
public class FactoryMethodSolvesCouplingProblem {
    public static void main() {
        /*Concrete implementation are exposed*/
        Payment c = new Card();
        Payment u = new Upi();
        Payment w = new Wallet();
    }
}