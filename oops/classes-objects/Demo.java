public class Demo {
    public static void main(String[] args){
        System.out.println("Hello World");

        Car car1 = new Car();
        Car car2 = new Car();
        Car car3 = new Car();

        car1.brand = "BMW";
        car2.brand = "Mercedes";
        car3.brand = "Ferrari";

        car1.color = "black";
        car2.color = "navy blue";
        car3.color = "red";

        car1.drive();
        car2.drive();
        car3.drive();
    }
}
class Car{
    String brand;
    String color;

    void drive(){
        System.out.println("Driving the car");
    }
}

//Car is a class
//Brand and color are properties