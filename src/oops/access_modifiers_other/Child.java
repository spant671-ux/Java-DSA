package oops.access_modifiers_other;

import oops.access_modifiers.Person;

// Child.java — Subclass in a Different Package (Access Modifiers Demo)
//
// Demonstrates access from a subclass outside `oops.access_modifiers`:
//   - `protected` and `public` are accessible via inheritance.
//   - `private` and `default` are NOT accessible.

public class Child extends Person {
    public void show() {
        // System.out.println(priv); // compile error: private
        // System.out.println(def);  // compile error: default (same package only)
        System.out.println(prot);    // accessible: subclass
        System.out.println(pub);     // accessible: public
    }
}
