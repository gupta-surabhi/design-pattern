package com.example.interview.designpatterns.singletoncreational;

public class SingletonLazyBillPugh {

    private SingletonLazyBillPugh () {
        System.out.println("SingletonLazyBillPugh Created");
    }

    /*
     * is initialized exactly once when 1st called.
     * Advantages - Lazy ,Thread-safe ,No synchronization, Fast, Clean code
     * Disadvantage - Not Clone, Serialization and Reflection Safe.
     * Can be breached when class is loaded multiple time like in Hot Deployment
     */
    private static class InstanceHolder {
        private static final SingletonLazyBillPugh INSTANCE = new SingletonLazyBillPugh();
    }

    public static SingletonLazyBillPugh getInstance() {
        return InstanceHolder.INSTANCE;
    }
}
