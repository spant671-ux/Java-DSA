package oops.access_modifiers_other;

import oops.access_modifiers.Person;

// OtherClass.java — Non-Subclass in a Different Package (Access Modifiers Demo)
//
// Demonstrates access from an unrelated class outside `oops.access_modifiers`:
//   - ONLY `public` is accessible.
//   - `private`, `default`, and `protected` are NOT accessible.

public class OtherClass {
    public void show() {
        Person p = new Person();

        // System.out.println(p.priv); // compile error: private
        // System.out.println(p.def);  // compile error: default (same package only)
        // System.out.println(p.prot); // compile error: not a subclass in another package
        System.out.println(p.pub);     // accessible: public
    }
}
