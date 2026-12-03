package com.example.interview.designpatterns.buildercreational;

/*
* Builder Pattern = How to construct/build a complex object?
* Builder Pattern separates the construction of a complex object from its representation,
  allowing the same construction process to create different representations.
  It is commonly used to avoid telescoping constructors and to create immutable objects in a readable way.
* Telescoping Constructor Problem: Need many constructor with required properties.
  Thus, Constructor explosion.
  Difficult to create an obj when a class will have lots of field say 15 or more.
  and lots of them are required to construct an object.
  the class may have many constructors as per need.
  Also, it's hard to know about the meaning of the all field.
* Example: House. House(...), House(..., pool), House(..., garage), House(..., garage, pool, garden) etc.
* Therefore, readability problem while constricting object as client does not know what is getting built by just looking at the object creation.
* new House(..., true, false, true); X
*
* When to use:
  - Object has many parameters
  - Several optional parameters exist
  - Construction must occur step-by-step
  - Construction process should be separate from representation
  
* Party Involved : Product, Builder, Concrete Builder, Director
* Parties Involved:
* Product -> House
* Builder -> HouseBuilder -> Defines the contract/steps required to build a House.
* Concrete Builder -> BasicHouseBuilder/LaxuryHouseBuilder -> Implements the building steps and assembles the House.
* Director -> House Director -> Controls the sequence/order in which the building steps are executed.
  It is used to preserve the order or for the reusablity purpose.
* Client -> User of the pattern.
*
* Rule: All builders follow the same construction process.
* Therefore, even the things which are not required in basic house
  needs to be overridden in BasicHouseBuilder.
* Problem: This violates OCP=Open Closed Principle
  as if any kind of builder lets say vila needs home theater then
  it will change this interface and every subclass of it which even dont require it.
* That is why tradition GOF is highly critisized.
* Also, House is a overthinked example of GOF.
* As, GOF must have Director but for a house only foundation, walls and roof should be in order
* but almost every other things can be built individually in any order.
* Solution : fluent Builder is used. But it wants clients to take care of the order.
* and for house builder itself can run validation to throw exception when wrong order is choosen.

* Vs Abstract Factory Pattern ->
  Builder Pattern = how to build a complex object step by step?
  Abstract Factory Pattern = which family of the objects to be created? (button, text et...)
* Director is not a Template Pattern
  -> Template is defined in the parent class.
     It use inheritance (class Child extends Parent) to allow subclasses to override the behavious.
     i.e. Restaurent and for factory pattern its subclasses just creates the required product.
  -> Director is not an individual class (not a parent of any class) where object is contructed.
     It uses composition (construct(HouseBuilder builder)) where we pass builder object to it.
     so behavior can be changed by only passing different builder object to it.
* */
public class BuilderSolvesTelescopingConstructorProblem {
}
