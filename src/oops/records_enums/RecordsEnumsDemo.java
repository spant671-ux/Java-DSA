package oops.records_enums;

// RecordsEnumsDemo.java — Records & Enums in Java
//
// Core Concepts:
//   - record : Concise immutable data class (Java 16+). Automatically generates
//              private final fields, constructor, getters, equals(), hashCode(), and toString().
//              Records are implicitly `final` and cannot extend another class.
//   - enum   : Fixed set of named constants (e.g., days, roles, statuses).
//              Type-safe; can hold fields, constructors, and methods.

// 1. Record — compact immutable data carrier
record Person(String name, int age) {
    // Accessor methods are `name()` and `age()` (not `getName()` / `getAge()`)
}

// 2. Enum — fixed set of named constants
enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY;

    boolean isWeekend() {
        return this == SATURDAY || this == SUNDAY;
    }
}

public class RecordsEnumsDemo {
    public static void main(String[] args) {
        // Record demo
        Person p1 = new Person("Sans", 22);
        Person p2 = new Person("Sans", 22);
        System.out.println(p1);            // Person[name=Sans, age=22]
        System.out.println(p1.name());     // Sans
        System.out.println(p1.equals(p2)); // true (value-based equality)

        // Enum demo
        Day today = Day.SATURDAY;
        System.out.println(today);             // SATURDAY
        System.out.println(today.isWeekend()); // true
    }
}
