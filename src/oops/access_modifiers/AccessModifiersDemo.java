package oops.access_modifiers;

import oops.access_modifiers_other.Child;
import oops.access_modifiers_other.OtherClass;

// AccessModifiersDemo.java — Access Modifiers in Java
//
// Access modifiers control where a class, field, constructor, or method
// can be accessed from:
//   - private   : accessible ONLY inside the same class where it is declared.
//   - default   : accessible inside the same package (no keyword; package-private).
//   - protected : accessible in the same package AND subclasses in other packages.
//   - public    : accessible from everywhere (any class in any package).
//
// Visibility Table:
//   Modifier   | Same Class | Same Package | Subclass (Other Pkg) | Everywhere
//   -----------+------------+--------------+----------------------+-----------
//   private    |    YES     |      NO      |          NO          |     NO
//   default    |    YES     |     YES      |          NO          |     NO
//   protected  |    YES     |     YES      |         YES          |     NO
//   public     |    YES     |     YES      |         YES          |    YES

public class AccessModifiersDemo {
    public static void main(String[] args) {
        Person p = new Person();

        // 1. Same class — all 4 accessible
        p.show();

        // 2. Same package — default, protected, and public accessible
        // System.out.println(p.priv); // compile error: private
        System.out.println(p.def);
        System.out.println(p.prot);
        System.out.println(p.pub);

        // 3. Subclass in another package — protected and public accessible
        new Child().show();

        // 4. Non-subclass in another package — public only
        new OtherClass().show();
    }
}
