package com.example.interview.designpatterns.factorycreational;

import com.example.interview.designpatterns.factorycreational.factorymethod.*;
import com.example.interview.designpatterns.factorycreational.factorymethod.*;

public class Client {
    public static void main() {
        /*
         * Restaurant = creator
         * Object creation is delegated to subclasses of the Restaurant
         * = McDRestaurent/KFCRestaurant = Concrete Creator/Factory
         * So Restaurent does not know what to create its subclasses do.
         * It just asks for object and performs action.
         * Strategy = Then what action/behavior ll be performed is dependent on the constructed obj.
         *
         * Also, protected methods are accessible to any class with in a package
         * or within every subclass within or outside the package.
         * orderBurger() = Template method -> calls r.getAvailableBurger() = factory method
         * These factory method should not be accessible to the clients if we have the template method.
         * Thus, client should always be in the different package.
         *
         * PaymentFactory -> Abstract Creator
         * CardPaymentFactory -> Concrete Creator (Factory)
         * WalletPaymentFactory -> Concrete Creator (Factory)
         * Payment -> Product
         * CardPayment -> Concrete Product
         * WalletPayment -> Concrete Product
         */

        Restaurant r = new McDRestaurent();
        //template method
        r.orderBurger();

        PaymentFactory pf = new CardPaymentFactory();
        //factory method
        Payment p = pf.choosePaymentMethod();
        p.pay();

        Restaurant r1 = new KFCRestaurent();
        r1.orderBurger();
        PaymentFactory pf1 = new WalletPaymentFactory();
        Payment p1 = pf1.choosePaymentMethod();
        p1.pay();
    }
}
