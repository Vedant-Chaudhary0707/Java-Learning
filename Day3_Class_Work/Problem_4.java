// Calcilator Method
class Calculator{
    int add(int a, int b){
        return a+b;
    }

    int subtract(int a, int b){
        return a-b;
    }

    int multiply(int a, int b){
        return a*b;
    }
    
    float divide(int a, int b){
        if(b == 0){
            System.out.println("The Dinominator is zero hence the answer is :- infinity");
        }
        float div = a/b;
        return div;
    }

    void display(int add, int subtract, int multiply, float div){
        System.out.println("Addition :- " + add + "\nSubtraction :- " + subtract + "\nMultiplication :- " + multiply + "\nDivision :- " +div);
    }
}
public class Problem_4 {
    public static void main(String[] args) {
        Calculator obj = new Calculator();
       int add =  obj.add(10, 20);
       int sub =  obj.subtract(12, 13);
       int mul =  obj.multiply(13, 14);
       float div =  obj.divide(12, 13);

        obj.display(add,sub,mul,div);
    }
}
