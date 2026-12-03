package com.example.interview.designpatterns.buildercreational.overthinkedgofbuilder;

public interface HouseBuilder {
    public HouseBuilder buildWalls();
    public HouseBuilder buildRoof();
    public HouseBuilder buildFoundation();
    /*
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
    * */
    public HouseBuilder buildPool();
    public HouseBuilder buildGarden();
    public House build();
}
