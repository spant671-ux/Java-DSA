package oops.final_keyword;

// FinalKeywordDemo.java — The `final` Keyword in Java
//
// Core Concepts:
//   - final variable : Value cannot be reassigned once initialized (constant).
//   - final method   : Cannot be overridden by a subclass.
//   - final class    : Cannot be extended (no subclass allowed).

// 1. final class — cannot be inherited
final class Constants {
    static final double PI = 3.14159;
}

// class SubConstants extends Constants {} // compile error: cannot inherit final class

// 2. final method — cannot be overridden
class Parent {
    final void show() {
        System.out.println("Final method in Parent");
    }
}

class Child extends Parent {
    // @Override
    // void show() {} // compile error: cannot override final method
}

public class FinalKeywordDemo {
    public static void main(String[] args) {
        // 3. final variable — cannot be reassigned
        final int maxScore = 100;
        // maxScore = 200; // compile error: cannot assign a value to final variable

        System.out.println(maxScore);     // 100
        System.out.println(Constants.PI); // 3.14159

        Child child = new Child();
        child.show();                     // Final method in Parent
    }
}
