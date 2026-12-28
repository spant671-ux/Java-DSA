package oops.access_modifiers;

// Person.java — Base Class for Access Modifiers Demo
//
// Declares one field for each of Java's 4 access modifiers:
//   - private   : accessible ONLY inside this class.
//   - default   : accessible inside the same package (no keyword).
//   - protected : accessible in the same package + subclasses in other packages.
//   - public    : accessible from everywhere.

public class Person {
    private   String priv = "private";
              String def  = "default";
    protected String prot = "protected";
    public    String pub  = "public";

    // Inside the same class, all 4 modifiers are accessible
    public void show() {
        System.out.println(priv);
        System.out.println(def);
        System.out.println(prot);
        System.out.println(pub);
    }
}
