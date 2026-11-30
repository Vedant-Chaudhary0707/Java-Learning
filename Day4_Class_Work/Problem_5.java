// Method Overloading
class Calculator{
    void add(int a, int b){
        System.out.println("The Addition is :- " +(a+b));
    }

    void add(int a, int b, int c){
        System.out.println("The Addition is :- " +(a+b+c));
    }

    void add(double a, double b){
        System.out.println("The Addition is :- " +(a+b));
    }
}

public class Problem_5 {
    public static void main(String[] args) {
        Calculator obj = new Calculator();
        obj.add(10, 20);
        obj.add(10, 20, 30);
        obj.add(2.3, 3.3);

    }
}
