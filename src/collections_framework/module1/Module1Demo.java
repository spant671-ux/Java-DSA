package collections_framework.module1;

// Module1Demo.java — Java Collections Framework (Module 1)

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class Module1Demo {
    public static void main(String[] args) {
        //List or Collection -> Interfaces no obj creation

        //ArrayList -> Concrete Class
        ArrayList<Integer> list = new ArrayList<>();
        //add
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println(list);
        list.add(40);
        System.out.println(list);

        list.remove(0);
        System.out.println(list);

        //addAll
        List<Integer> list2 = new ArrayList<>();
        list2.add(101);
        list2.add(102);
        list2.add(20);

        list.addAll(list2);
        System.out.println(list);

        list.removeAll(list2);
        System.out.println(list);

        System.out.println(list.size());
        System.out.println("Printing list 2:" + list2);
        list2.clear();
        System.out.println(list2.size());

        //traversing list using iterator
        Iterator<Integer> iterator = list.iterator();
        while(iterator.hasNext()) {
            System.out.println("Element: "+ iterator.next());
        }

        List<Integer> list3 = new ArrayList<>();
        list3.add(11);
        list3.add(12);
        list3.add(14);
        System.out.println(list3.get(1));

//        List<Integer> list = new ArrayList<>();
//        Collection<Integer> collection = new ArrayList<>();
    }
}
