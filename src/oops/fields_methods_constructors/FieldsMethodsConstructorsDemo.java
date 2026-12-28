package oops.fields_methods_constructors;

// FieldsMethodsConstructorsDemo.java — OOP: Fields, Methods, Constructors & `this` Keyword in Java
//
// Core Concepts Demonstrated:
//   - Fields (Attributes / Instance Variables):
//       - Instance fields (`name`, `age`): each object gets its own copy on the Heap.
//       - Static field (`static int count`): shared by all objects of the class (Metaspace).
//       - Final field (`final int id`): constant value once assigned; cannot be reassigned.
//   - Constructor:
//       - Special block with the same name as the class and NO return type.
//       - Runs automatically when an object is created using `new`.
//       - Used to initialize an object's fields.
//   - `this` Keyword:
//       - Refers to the current object whose constructor or method is running.
//       - Resolves shadowing when parameter names match field names (`this.name = name`).
//   - Methods (Behaviors):
//       - Functions defined inside a class that describe what an object can do.
//
// What Happens When `new Student("Sans", 22)` Runs:
//   1. Class loading (first time only): JVM loads `Student` metadata into Method Area / Metaspace.
//   2. Memory allocation: JVM allocates object memory on the Heap and assigns default values.
//   3. Constructor execution: `super()` -> inline field initializers -> constructor body.
//   4. Reference returned: Heap address ticket is returned and stored in `s1` on the Stack.

public class FieldsMethodsConstructorsDemo {
    public static void main(String[] args) {
        // Allocates a Student object on the Heap, runs constructor, stores reference in `s1` (Stack)
        Student s1 = new Student("Sans", 22);

        // Accessing instance and final fields via the object reference `s1`
        System.out.println(s1.name); // "Sans"
        System.out.println(s1.id);   // 101

        // Calling an instance method on `s1`
        s1.study();                  // "Student is studying"
    }
}

class Student {
    // Instance fields — each Student object gets its own copy on the Heap
    String name;
    int age;

    // Static field — belongs to the class itself (shared across all objects, Metaspace)
    static int count;

    // Final field — constant once initialized; cannot be reassigned later
    final int id = 101;

    // Parameterized constructor — initializes fields when `new Student(...)` is called
    // `this.name` refers to the object's field; `name` refers to the constructor parameter
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Instance method — defines a behavior of a Student object
    void study() {
        System.out.println("Student is studying");
    }
}
