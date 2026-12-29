package oops.inheritance;

// InheritanceDemo.java — Inheritance, super & Method Overriding in Java
//
// Core Concepts:
//   - Inheritance (`extends`) : Child class reuses fields and methods from parent class.
//   - `super` keyword         : Calls parent constructor (`super(...)`) or method (`super.method()`).
//   - Method overriding       : Child class redefines a parent method with the same signature.
//   - `@Override` annotation  : Compile-time check ensuring the method actually overrides a parent method.
//   - Runtime polymorphism    : Parent reference pointing to a child object runs the child's version.

class Animal {
    // Parameterized constructor of the parent class
    Animal(String name) {
        System.out.println(name);
    }

    // Parent method — can be overridden by subclasses
    void sound() {
        System.out.println("Animal Sound..");
    }

    // Inherited directly by subclasses without overriding
    void eat() {
        System.out.println("Eating..");
    }
}

class Dog extends Animal {
    // Calls Animal's constructor using `super(...)`
    Dog() {
        super("Dog");
    }

    // Method overriding: extends parent behavior using `super.sound()`
    @Override
    void sound() {
        super.sound();
        System.out.println("Dog barks..");
    }
}

class Cat extends Animal {
    Cat() {
        super("Cat");
    }

    // Method overriding: completely replaces parent behavior
    @Override
    void sound() {
        System.out.println("Cat meows..");
    }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        // 1. Inheritance + `super` + overriding
        Dog dog = new Dog();
        dog.eat();   // inherited from Animal
        dog.sound(); // overridden in Dog (also calls super.sound())

        System.out.println();

        // 2. Method overriding replacing parent behavior completely
        Cat cat = new Cat();
        cat.eat();   // inherited from Animal
        cat.sound(); // overridden in Cat

        System.out.println();

        // 3. Runtime Polymorphism — parent reference holding a child object
        Animal pet = new Cat();
        pet.sound(); // calls Cat's sound(), NOT Animal's
    }
}
