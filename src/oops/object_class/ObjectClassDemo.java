package oops.object_class;

import java.util.Objects;

// ObjectClassDemo.java — The `Object` Class in Java
//
// Core Concepts:
//   - java.lang.Object : Root superclass of every class in Java (inherited implicitly).
//   - toString()       : Returns a readable string representation of an object.
//   - equals(obj)      : Compares object content (default `==` compares references only).
//   - hashCode()       : Returns an int hash; equal objects MUST return the same hashCode.
//   - getClass()       : Returns the runtime class metadata of the object.

class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "'}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student other = (Student) obj;
        return id == other.id && Objects.equals(name, other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}

public class ObjectClassDemo {
    public static void main(String[] args) {
        Student s1 = new Student(1, "Sans");
        Student s2 = new Student(1, "Sans");

        System.out.println(s1);                // calls toString()
        System.out.println(s1 == s2);          // false (different objects on Heap)
        System.out.println(s1.equals(s2));     // true  (same content)
        System.out.println(s1.hashCode() == s2.hashCode()); // true
        System.out.println(s1.getClass());     // class oops.object_class.Student
    }
}
