package oops.this_keyword;

// ThisKeywordDemo.java — The `this` Keyword in Java
//
// What is `this`?
//   - `this` is a reference variable pointing to the CURRENT object whose
//     constructor or method is currently executing.
//
// Common Uses Demonstrated Here:
//   1. Resolving shadowing in a constructor:
//        `this.name = name;` -> assigns parameter `name` to the object's field `name`.
//   2. Accessing the current object's field inside a method:
//        `return "Hello " + this.name;` -> reads the `name` belonging to whichever
//        object called the method (`s1` gives "Sans", `s2` gives "Prince").
//
// Note:
//   - `this` is a reserved keyword in Java, so it cannot be used as a package,
//     class, method, or variable name (hence package `oops.this_keyword`).

public class ThisKeywordDemo {
    public static void main(String[] args) {
        // Two separate Student objects on the Heap — each has its own `name` field
        Student s1 = new Student("Sans");
        Student s2 = new Student("Prince");

        // Inside `SayHelloToName()`, `this` refers to `s1` on the first call
        // and to `s2` on the second call
        System.out.println(s1.SayHelloToName()); // "Hello Sans"
        System.out.println(s2.SayHelloToName()); // "Hello Prince"
    }
}

class Student {
    // Instance field — stored separately inside each object on the Heap
    String name;

    // Constructor: `this.name` = current object's field, `name` = parameter
    Student(String name) {
        this.name = name;
    }

    // Instance method: returns a greeting using the calling object's own `name`
    String SayHelloToName() {
        return "Hello " + this.name;
    }
}
