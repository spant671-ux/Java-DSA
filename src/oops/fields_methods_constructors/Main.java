package oops.fields_methods_constructors;

public class Main {
    static void main(){
        Student s1 = new Student();
        s1.name = "Sans";
        s1.age = 22;
        System.out.println("s1.id");
    }
}

class Student{
    String name;
    int age;

    static int count;
    final int id = 101;
}
