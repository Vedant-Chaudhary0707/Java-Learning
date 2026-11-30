// Vehicle Hierarchy
class Vehicle{
    int speed = 250;
    String brand = "BWM";

    void display(){
        System.out.println("Brand :- " + brand + "\nSpeed :- " +speed);
    }
}

class Bike extends Vehicle{
    String name = "S100RR";
    int price = 4000000;
    @Override 
    void display(){
        System.out.println("Info of Bike : \nName :- "+name + "\nPrice :- " +price);
        super.display();
    }
}

class Car extends Vehicle{
    String name = "M4";
    int price = 20000000;
    @Override 
    void display(){
        System.out.println("Info of Car : \nName :- " + name + "\nPrice :- "+price);
        super.display();
    }

}

public class Problem_2 {
    public static void main(String[] args) {
        Vehicle obj = new Bike();
        obj.display();
        obj = new Car();
        obj.display();

    }
}
