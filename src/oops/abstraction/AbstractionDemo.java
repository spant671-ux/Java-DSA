package oops.abstraction;

// AbstractionDemo.java — Abstraction in Java
//
// Core Concepts:
//   - Abstraction     : Hiding implementation details and showing only essential behavior.
//   - abstract class  : Cannot be instantiated directly (`new Animal()` is a compile error).
//                       Can contain both abstract methods (no body) and concrete methods (with body).
//   - abstract method : Declared without a body; subclasses MUST override and implement it.
//   - Note            : Full abstraction is also achieved using `interface` (covered separately).

abstract class Animal {
    // Abstract method — subclass must provide the implementation
    abstract void sound();

    // Concrete method — shared behavior inherited by subclasses
    void sleep() {
        System.out.println("Sleeping..");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

public class AbstractionDemo {
    public static void main(String[] args) {
        // Animal a = new Animal(); // compile error: cannot instantiate abstract class

        Animal a1 = new Dog();
        a1.sound(); // Dog barks
        a1.sleep(); // Sleeping..

        Animal a2 = new Cat();
        a2.sound(); // Cat meows
        a2.sleep(); // Sleeping..
    }
}
