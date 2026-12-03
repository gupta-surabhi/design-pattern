package com.example.interview.designpatterns.singletoncreational;


public class SingletonEager {
    /*
     * The instance is created immediately when the class is loaded.
     * Advantages - Simple, Thread-safe, No synchronization overhead
     * Disadvantages -
     * Memory allocated even if object is never used
     * Slow startup if object creation is expensive
     * Not Clone, Serialization and Reflection Safe.
     * */
    private static final SingletonEager INSTANCE = new SingletonEager();
    private SingletonEager() {
        System.out.println("SingletonEager Created");
    }
    public static SingletonEager getInstance() {
        return INSTANCE;
    }
}

