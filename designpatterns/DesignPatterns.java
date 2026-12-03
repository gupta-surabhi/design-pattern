package com.example.interview.designpatterns;

/*
 * reusable solution of the common probs -
 * maintainablity
 * reusablity
 * scalablity
 *
 * Types of Design Patterns in Java
 * 1. Creational = object creation.
 * Singleton, Factory Method, Abstract Factory, Builder, Prototype.
 * 2. Structural = object composition.
 * Adapter, Bridge, Composite, Decorator, Facade, Flyweight, Proxy.
 * 3. Behavioral = Object communication and interaction between objects.
 * Observer, Strategy, Command, Iterator, State, Template Method,
 * Chain of Responsibility, Mediator, Visitor, Interpreter, Memento.
 * */
public class DesignPatterns {

    public static void main() {

        /*-----Creational---------*/
        System.out.println("""
                /*
                 * ---------------------------------- Singleton ----------------------------------
                 * Joshua Bloch Enum is Excellent as breach is handled by the jvm
                 * Lazy = only gets initialized by jvm once when it is called for the 1st time.
                 * Thread safe = jvm guarantees sync to initalize it only once upon 1st call.
                 * Clone safe = compilation error on clone override and
                   jvm by default override clone to throw CloneNotSupportedException.
                 * Serialization safe = JVM does not create new SingletonLazyJoshuaBlochExcellent() on deselialization.
                   serialization writes -> Enum class name=SingletonLazyJoshuaBlochExcellent, Constant name=INSTANCE.
                   deserialization reads -> Enum.valueOf(SingletonLazyJoshuaBlochExcellent.class,"INSTANCE");
                 * Reflection safe = Enum constructors are treated specially by the JVM.
                   The JVM contains explicit checks preventing.
                   IllegalArgumentException: Cannot reflectively create enum objects
                 *
                 * Note :
                 * Spring boot only maintains the map per bean instance for singleton.
                 * It does not serialize controller, component, service, repository, configuration. Hence, singleton.
                 * It serializes/deserializes entity, kafka msg, request and response, json ObjectMapper which are not supposed to be singleton.
                 * It component beans does not support cloning so no breach.
                 * As thread per request operates on these beans so components should not be mutable i.e. should be stateless.
                 * As the beans are not tread safe for mutation but remains singleton.
                 * example class level counter and then counter++ in service methods. X
                 * Internally :
                 * class BeanFactory { private Map<String, Object> singletonObjects = new ConcurrentHashMap<>(); }
                 * singletonObjects.put("userService", new UserService());
                 * singletonObjects.get("userService");
                 * ---------------------------------------------------------------------------------------
                 */
                """);
    }

}

