package oops.classes_objects;

public class ClassesObjectsDemo {
    public static void main(String[] args) {

        Car car1 = new Car();
        Car car2 = new Car();
        Car car3 = new Car();

        car1.brand = "Mercedes";
        car2.brand = "Ferrari";
        car3.brand = "BMW";

        car1.color = "navy blue";
        car2.color = "red";
        car3.color = "black";

        car1.drive();
        car2.drive();
        car3.drive();
    }
}

class Car {
    String brand;
    String color;

    void drive() {
        System.out.println("Driving the car");
    }
}
