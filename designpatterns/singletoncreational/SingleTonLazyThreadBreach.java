package com.example.interview.designpatterns.singletoncreational;

class SingleTonLazyThreadBreach {
    public static SingleTonLazyThreadBreach INSTANCE;
    private SingleTonLazyThreadBreach() {
        System.out.println("SingleTonLazyThreadBreach Created");

    }
    /*
     * Not Thread Safe 
     * Thread-1 -> instance == null
     * Thread-2 -> instance == null
     * Thread-1 creates object
     * Thread-2 creates another object
     */
    public static SingleTonLazyThreadBreach getInstance() {
        if (null==INSTANCE)
            INSTANCE = new SingleTonLazyThreadBreach();
        return INSTANCE;
    }
}

class SingleTonLazySynchronized {
    public static SingleTonLazySynchronized INSTANCE;
    private SingleTonLazySynchronized() {
        System.out.println("SingleTonLazySynchronized Created");

    }
    /*
     * Advantage - Thread Safe
     * Disadvantage - Every call acquires lock = performance cost
     */
    synchronized public static SingleTonLazySynchronized getInstance() {
        if (null==INSTANCE)
            INSTANCE = new SingleTonLazySynchronized();
        return INSTANCE;
    }
}

class SingleTonLazySyncVolatileDoubleCheck {
    /*
     * jvm may reorder -> allocate memory, assign reference, initialize object
     * To prevent reading partially constructed object by other threads
     * */
    public static volatile SingleTonLazySyncVolatileDoubleCheck INSTANCE;
    private SingleTonLazySyncVolatileDoubleCheck() {
        System.out.println("SingleTonLazySyncVolatileDoubleCheck Created");

    }
    /*
     * Advantage - Lazy, Thread Safe, only sync on 1st creation
     * Disadvantage - Every call acquires lock = performance cost
     * Not Clone, Serialization and Reflection Safe.
     */
    synchronized public static SingleTonLazySyncVolatileDoubleCheck getInstance() {
        if (null==INSTANCE) {
            synchronized (SingleTonLazySyncVolatileDoubleCheck.class) {
                if (null == INSTANCE) {
                    INSTANCE = new SingleTonLazySyncVolatileDoubleCheck();
                }
            }
        }

        return INSTANCE;
    }
}