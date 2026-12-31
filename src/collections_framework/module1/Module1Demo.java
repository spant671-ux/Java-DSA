package collections_framework.module1;

// Module1Demo.java — Java Collections Framework (Module 1)
//
// Topics Covered:
//   - ArrayList / List : `List` and `Collection` are interfaces (cannot instantiate directly).
//                        `ArrayList` is a concrete resizable-array implementation.
//   - Methods Used     : add, remove, addAll, removeAll, size, clear,
//                        iterator, get, set, toArray, contains.

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Module1Demo {
    public static void main(String[] args) {
        // -------------------------------------------------------------
        // 1. ArrayList Basics (add, remove)
        // -------------------------------------------------------------
        // List / Collection -> Interfaces (no direct object creation)
        // ArrayList         -> Concrete class
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println(list);

        list.add(40);
        System.out.println(list);

        list.remove(0);
        System.out.println(list);

        // -------------------------------------------------------------
        // 2. Bulk Operations (addAll, removeAll, size, clear)
        // -------------------------------------------------------------
        List<Integer> list2 = new ArrayList<>();
        list2.add(101);
        list2.add(102);
        list2.add(20);

        list.addAll(list2);
        System.out.println(list);

        list.removeAll(list2);
        System.out.println(list);

        System.out.println(list.size());
        System.out.println("Printing list 2: " + list2);

        list2.clear();
        System.out.println(list2.size());

        // -------------------------------------------------------------
        // 3. Traversing Using Iterator
        // -------------------------------------------------------------
        Iterator<Integer> iterator = list.iterator();
        while (iterator.hasNext()) {
            System.out.println("Element: " + iterator.next());
        }

        // -------------------------------------------------------------
        // 4. Access, Update, Conversion & Search (get, set, toArray, contains)
        // -------------------------------------------------------------
        List<Integer> list3 = new ArrayList<>();
        list3.add(11);
        list3.add(12);
        list3.add(14);

        System.out.println(list3.get(1));

        System.out.println("Before set: " + list3);
        list3.set(0, 100);
        System.out.println("After set: " + list3);

        Object[] arr = list3.toArray();
        for (Object obj : arr) {
            System.out.println(obj);
        }

        System.out.println(list3.contains(100));

        // Polymorphic references:
        // List<Integer> list = new ArrayList<>();
        // Collection<Integer> collection = new ArrayList<>();
    }
}
