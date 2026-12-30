package oops.sealed_classes;

// SealedClassesDemo.java — Sealed Classes in Java
//
// Core Concepts:
//   - sealed class : Restricts which classes are allowed to extend it (Java 17+).
//   - permits      : Explicitly lists every permitted direct subclass.
//   - Subclass rule: Every permitted subclass MUST be declared as one of:
//                      - `final`     : cannot be extended further.
//                      - `sealed`    : restricts its own subclasses too.
//                      - `non-sealed`: reopens inheritance to any class.

sealed class Shape permits Circle, Rectangle, Triangle {
    void describe() {
        System.out.println("This is a shape");
    }
}

// `final` — no class can extend Circle
final class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }
}

// `non-sealed` — any class can extend Rectangle
non-sealed class Rectangle extends Shape {
    double width, height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
}

// `sealed` — further restricts its own subclasses
sealed class Triangle extends Shape permits RightTriangle {
}

final class RightTriangle extends Triangle {
}

public class SealedClassesDemo {
    public static void main(String[] args) {
        Shape s1 = new Circle(5);
        Shape s2 = new Rectangle(4, 6);
        Shape s3 = new RightTriangle();

        s1.describe();
        s2.describe();
        s3.describe();
    }
}
