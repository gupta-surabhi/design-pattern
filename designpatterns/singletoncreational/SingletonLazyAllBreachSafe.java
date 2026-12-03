package com.example.interview.designpatterns.singletoncreational;


import java.io.*;
import java.lang.reflect.InvocationTargetException;

/*
* Best Bill Pugh with Cloneable, Serializable, Runnable and Reflection Hndling */
public class SingletonLazyAllBreachSafe implements Cloneable, Serializable, Runnable {

    public static void main() throws CloneNotSupportedException, IOException, ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException, InterruptedException {

        SingletonLazyBillPughAllBreach billPugh = SingletonLazyBillPughAllBreach.getInstance();
        SingletonLazyVolatileSyncDCLAllBreach volatileSyncDCL = SingletonLazyVolatileSyncDCLAllBreach.getInstance();
        SingletonEagerAllBreach eager = SingletonEagerAllBreach.getInstance();
        /*
        * Bill Pugh breach safe is best
        * Joshua Bloch Enum is Excellent as breach is handled by the jvm
        * */
        SingletonLazyAllBreachSafe safe = SingletonLazyAllBreachSafe.getInstance();

        Thread runnableSafe1  = new Thread(safe);
        Thread runnableSafe2  = new Thread(safe);


        System.out.println("------------Thread Breach--------------");
        runnableSafe1.start();
        runnableSafe2.start();
        runnableSafe1.join();
        runnableSafe2.join();
        System.out.println();

        /*Cloning*/
        System.out.println("------------Cloning--------------");
        System.out.println(billPugh.equals(billPugh.clone()));
        System.out.println(volatileSyncDCL.equals(volatileSyncDCL.clone()));
        System.out.println(eager.equals(eager.clone()));
        System.out.println(safe.equals(safe.clone()));
        System.out.println("------------Cloning--------------");

        /*Serialization*/
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(new File("serialization.txt")));
        oos.writeObject(billPugh);
        oos.writeObject(volatileSyncDCL);
        oos.writeObject(eager);
        oos.writeObject(safe);

        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(new File("serialization.txt")));

        System.out.println("------------Serialization--------------");
        System.out.println(billPugh.equals(ois.readObject()));
        System.out.println(volatileSyncDCL.equals(ois.readObject()));
        System.out.println(eager.equals(ois.readObject()));
        System.out.println(safe.equals(ois.readObject()));
        System.out.println("------------Serialization--------------");
        System.out.println();

        /*Reflection*/
        var billPughConstructor = billPugh.getClass().getDeclaredConstructor();
        billPughConstructor.setAccessible(true);
        var volatileSyncDCLConstructor = volatileSyncDCL.getClass().getDeclaredConstructor();
        volatileSyncDCLConstructor.setAccessible(true);
        var eagerConstructor = eager.getClass().getDeclaredConstructor();
        eagerConstructor.setAccessible(true);
        var safeConstructor = safe.getClass().getDeclaredConstructor();
        safeConstructor.setAccessible(true);

        System.out.println("------------Reflection--------------");
        System.out.println(billPugh.equals(billPughConstructor.newInstance()));
        System.out.println(volatileSyncDCL.equals(volatileSyncDCLConstructor.newInstance()));
        System.out.println(eager.equals(eagerConstructor.newInstance()));
        System.out.println(safe.equals(safeConstructor.newInstance()));
        System.out.println("------------Reflection--------------");
        System.out.println();
    }


    private SingletonLazyAllBreachSafe() {
        if (null != InstanceHolder.INSTANCE)
            throw new RuntimeException("Reflection object creation is not supported");
        System.out.println("SingletonLazyAllBreachSafe Created");
    }

    @Override
    public void run() {
        var threadBreach = SingleTonLazyThreadBreach.getInstance();
        System.out.println(threadBreach.hashCode());
        System.out.println("------------Thread Breach--------------");

        System.out.println("------------Bill Pugh Thread Breach Safe--------------");
        var threadBreachB = SingletonLazyAllBreachSafe.getInstance();
        System.out.println(threadBreachB.hashCode());
        System.out.println("------------Bill Pugh Thread Breach Safe--------------");
    }


    private static class InstanceHolder {
        private static final SingletonLazyAllBreachSafe INSTANCE = new SingletonLazyAllBreachSafe();
    }

    public static SingletonLazyAllBreachSafe getInstance() {
        return InstanceHolder.INSTANCE;
    }

    @Override
    public SingletonLazyAllBreachSafe clone() {
        //throw new CloneNotSupportedException("Singleton can not be cloned");
        //or
        return InstanceHolder.INSTANCE;
    }

    private Object readResolve() {
        return InstanceHolder.INSTANCE;
    }
}

class SingletonLazyBillPughAllBreach implements Cloneable, Serializable {

    private SingletonLazyBillPughAllBreach() {
        System.out.println("SingletonLazyAllBreach Created");
    }

    private static class InstanceHolder {
        private static final SingletonLazyBillPughAllBreach INSTANCE = new SingletonLazyBillPughAllBreach();
    }

    public static SingletonLazyBillPughAllBreach getInstance() {
        return InstanceHolder.INSTANCE;
    }

    @Override
    public SingletonLazyBillPughAllBreach clone() throws CloneNotSupportedException {
        return (SingletonLazyBillPughAllBreach) super.clone();
    }
}

class SingletonLazyVolatileSyncDCLAllBreach implements Cloneable, Serializable {
    private static volatile SingletonLazyVolatileSyncDCLAllBreach INSTANCE;

    private SingletonLazyVolatileSyncDCLAllBreach() {
        System.out.println("SingletonLazyVolatileDCLAllBreach Created");
    }

    public static SingletonLazyVolatileSyncDCLAllBreach getInstance() {
        if (null == INSTANCE) {
            synchronized (SingletonLazyVolatileSyncDCLAllBreach.class) {
                if (null == INSTANCE) {
                    INSTANCE = new SingletonLazyVolatileSyncDCLAllBreach();
                }
            }
        }
        return INSTANCE;
    }

    @Override
    public SingletonLazyVolatileSyncDCLAllBreach clone() throws CloneNotSupportedException {
        return (SingletonLazyVolatileSyncDCLAllBreach) super.clone();
    }
}

class SingletonEagerAllBreach implements Cloneable, Serializable {

    private static final SingletonEagerAllBreach INSTANCE = new SingletonEagerAllBreach();

    private SingletonEagerAllBreach() {
        System.out.println("SingletonEagerAllBreach Created");
    }


    public static SingletonEagerAllBreach getInstance() {
        return SingletonEagerAllBreach.INSTANCE;
    }

    @Override
    public SingletonEagerAllBreach clone() throws CloneNotSupportedException {
        return (SingletonEagerAllBreach) super.clone();
    }
}
