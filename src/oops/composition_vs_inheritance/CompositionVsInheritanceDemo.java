package oops.composition_vs_inheritance;

// CompositionVsInheritanceDemo.java — Composition vs Inheritance in Java
//
// Core Concepts:
//   - Inheritance (IS-A)  : Child class extends parent class (`Dog extends Animal`).
//                           Creates tight coupling; Java allows single class inheritance only.
//   - Composition (HAS-A) : A class holds an object of another class as a field (`Car` has an `Engine`).
//                           Creates loose coupling and is more flexible than inheritance.
//   - Rule of thumb       : Use inheritance for true IS-A relationships; prefer composition for HAS-A.

// 1. Inheritance (IS-A) — Dog IS-A Animal
class Animal {
    void eat() {
        System.out.println("Eating..");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog barks");
    }
}

// 2. Composition (HAS-A) — Car HAS-A Engine
class Engine {
    void start() {
        System.out.println("Engine started");
    }
}

class Car {
    private Engine engine;

    Car(Engine engine) {
        this.engine = engine;
    }

    void drive() {
        engine.start();
        System.out.println("Car is driving");
    }
}

public class CompositionVsInheritanceDemo {
    public static void main(String[] args) {
        // Inheritance (IS-A)
        Dog dog = new Dog();
        dog.eat();
        dog.bark();

        // Composition (HAS-A)
        Engine engine = new Engine();
        Car car = new Car(engine);
        car.drive();
    }
}
