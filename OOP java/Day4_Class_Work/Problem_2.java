// Vehicle Hierarchy
class Vehicle{
    int speed;
    String brand;

    void display(){
        System.out.println("Brand :- " + brand + "\nSpeed :- " +speed);
    }
}

class Bike extends Vehicle{
    String name;
    int price;

    void display(){
        System.out.println("Info of Bike : \nName :- "+name + "\nPrice :- " +price);
    }
}

public class Problem_2 {
    public static void main(String[] args) {
        

    }
}
