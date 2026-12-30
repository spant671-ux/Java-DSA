package oops.static_keyword;

// StaticKeywordDemo.java — The `static` Keyword in Java
//
// Core Concepts:
//   - static field   : Belongs to the class, NOT to individual objects.
//                      Shared across all objects (stored in Method Area / Metaspace).
//   - static method  : Can be called using the class name without creating an object.
//                      Cannot directly access instance fields or `this`.
//   - static block   : Runs once automatically when the class is first loaded.

class Student {
    String name;          // instance field — unique per object
    static int count = 0; // static field   — shared by all Student objects

    // Static block — executes once when Student class is loaded
    static {
        System.out.println("Student class loaded");
    }

    Student(String name) {
        this.name = name;
        count++;
    }

    // Static method — called via Student.showCount()
    static void showCount() {
        System.out.println("Total students: " + count);
        // System.out.println(name); // compile error: cannot access instance field
    }
}

public class StaticKeywordDemo {
    public static void main(String[] args) {
        Student s1 = new Student("Sans");
        Student s2 = new Student("Prince");

        System.out.println(s1.name + ", " + s2.name);
        Student.showCount(); // Total students: 2
    }
}
