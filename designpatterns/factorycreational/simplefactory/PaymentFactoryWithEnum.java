package com.example.interview.designpatterns.factorycreational.simplefactory;

import com.example.interview.designpatterns.factorycreational.Card;
import com.example.interview.designpatterns.factorycreational.Payment;
import com.example.interview.designpatterns.factorycreational.Upi;
import com.example.interview.designpatterns.factorycreational.Wallet;

/*
 * Real example different dbs mysql, oracle etc.
 * Connection connection = ConnectionFactory.create(dbType);
 * */
public class PaymentFactoryWithEnum {
    static void main() {
        Payment c = PaymentFactoryLazyPolymorphism.CARD.register();
        c.pay();
        Payment u = PaymentFactoryLazyPolymorphism.UPI.register();
        u.pay();
        Payment w = PaymentFactoryLazyPolymorphism.WALLET.register();
        w.pay();

        c = PaymentFactoryLazyType.CARD.getPaymentMethod();
        c.pay();
        u = PaymentFactoryLazyType.UPI.getPaymentMethod();
        u.pay();
        w = PaymentFactoryLazyType.WALLET.getPaymentMethod();
        w.pay();

        c = PaymentFactoryEager.CARD.getPaymentMethod();
        c.pay();
        u = PaymentFactoryEager.UPI.getPaymentMethod();
        u.pay();
        w = PaymentFactoryEager.WALLET.getPaymentMethod();
        w.pay();
    }
}


enum PaymentFactoryLazyPolymorphism {
    CARD {
        @Override
        public Payment register() {
            return new Card();
        }
    }, UPI {
        @Override
        public Payment register() {
            return new Upi();
        }
    },
    WALLET {
        @Override
        public Payment register() {
            return new Wallet();
        }
    };

    //Required so that enum method can be visible and called in main()
    public abstract Payment register();
}


/*safe for statefulness as every time new object*/
enum PaymentFactoryLazyType {
    CARD, UPI, WALLET;

    public Payment getPaymentMethod() {
        return switch (this) {
            case CARD -> new Card();
            case UPI -> new Upi();
            case WALLET -> new Wallet();
        };
    }
}


/*Not safe for statefulness*/
enum PaymentFactoryEager {
    CARD(new Card()), UPI(new Upi()), WALLET(new Wallet());

    private final Payment payment;

    PaymentFactoryEager(Payment payment) {
        this.payment = payment;
    }

    public Payment getPaymentMethod() {
        return this.payment;
    }
}
