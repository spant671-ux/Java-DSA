package oops.polymorphism;

// PolymorphismDemo.java — Polymorphism (Compile-Time & Runtime) in Java
//
// Core Concepts:
//   - Polymorphism            : Same method name behaving differently depending on context.
//   - Compile-time (Static)   : Method overloading — same name, different parameter list.
//                               Resolved by the compiler at compile time.
//   - Runtime (Dynamic)       : Method overriding — child class redefines parent method.
//                               Resolved by the JVM at runtime based on the actual object.

// 1. Compile-Time Polymorphism (Method Overloading)
class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}

// 2. Runtime Polymorphism (Method Overriding)
class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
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

public class PolymorphismDemo {
    public static void main(String[] args) {
        // Compile-time polymorphism — compiler picks the matching `add` overload
        Calculator calc = new Calculator();
        System.out.println(calc.add(2, 3));        // 5
        System.out.println(calc.add(2, 3, 4));     // 9
        System.out.println(calc.add(2.5, 3.5));    // 6.0

        // Runtime polymorphism — parent reference holding child objects
        Animal a1 = new Dog();
        Animal a2 = new Cat();
        a1.sound(); // Dog barks
        a2.sound(); // Cat meows
    }
}
