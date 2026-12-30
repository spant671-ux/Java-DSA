package oops.interfaces;

// InterfacesDemo.java — Interfaces in Java
//
// Core Concepts:
//   - interface        : A contract specifying what methods a class must implement.
//   - Fields           : Implicitly `public static final` (constants).
//   - Methods          : Implicitly `public abstract` (unless `default` or `static`).
//   - `implements`     : A class implements one or more interfaces (multiple inheritance).
//   - `default` method : Optional method with a body inside an interface (Java 8+).

interface Flyable {
    void fly();

    default void land() {
        System.out.println("Landing safely");
    }
}

interface Swimmable {
    void swim();
}

// Multiple inheritance via interfaces
class Duck implements Flyable, Swimmable {
    @Override
    public void fly() {
        System.out.println("Duck is flying");
    }

    @Override
    public void swim() {
        System.out.println("Duck is swimming");
    }
}

public class InterfacesDemo {
    public static void main(String[] args) {
        Duck duck = new Duck();
        duck.fly();  // Duck is flying
        duck.land(); // Landing safely (default method)
        duck.swim(); // Duck is swimming

        // Interface reference holding an implementing object
        Flyable f = new Duck();
        f.fly();     // Duck is flying
    }
}
