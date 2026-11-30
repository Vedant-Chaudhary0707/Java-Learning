//Area calculator Overloading
class Calculator{
    float area(int side){
        return side*side;
    }

    float area(int length, int breadth){
        return length * breadth;
    }

    double area(float radius){
        return (3.14 * radius * radius);
    }
}

public class Problem_6 {
    public static void main(String[] args) {
        Calculator obj = new Calculator();
        obj.area(5);
        obj.area(12, 13);
        obj.area(4.5656);

    }
}
