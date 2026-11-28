public class Exercise {
    // Problem 1 :- Personal Introduction
     public static void main(String args[]) {
        System.out.println("Personal Introduction:-\nName :- Vedant Chaudhary\nCollege :- Saraswati College of Engineering, Kharghar\nBranch :- Computer Engineering\nCourse :- Java Programming");

    // Problem 2 :- Basic Calculator
        int num1 = 7;
        int num2 = 10;
       
        int sum = num1 + num2;
        int diff = num1 - num2;
        int mul = num1 * num2;
        double div = num1 / num2;
        int remainder = num1 % num2;

        System.out.println("Summation :- " +sum);
        System.out.println("Difference :- " +diff);
        System.out.println("Multiplication :- " +mul);
        System.out.println("Quotient :- " +div);
        System.out.println("Remainder :- " +remainder);

    // Problem 3 :- Rectanlge Calculation
        int Length = 5;
        int Breadth = 7;

        double area = Length * Breadth;
        int perimeter = 2 * (Length + Breadth);

        System.out.println("Area of Rectangle :- " +area);
        System.out.println("Perimeter of Rectangle :- " +perimeter);

    // Probelm 4 :- Temperature Conversion
        int temp = 35;
        double far = (temp * (9/5)) + 32;

        System.out.println("Tempersture in Farenheit :- " + far);

    // Problem 5 :- Student marks
        int Sub1 = 34;
        int Sub2 = 60;
        int Sub3 = 80;
        int Sub4 = 84;
        int Sub5 = 74;

        int total = Sub1 + Sub2 + Sub3 + Sub4 + Sub5;
        float avg = total / 5;

        System.out.println("Total :- " +total);
        System.out.println("Average :- " +avg);

    // Problem 6 :- Swap two Numbers
        int a = 5;
        int b = 6;

        System.out.println("a is :- " +a);
        System.out.println("b is :- " +b);
        int empty = a;
        a = b;
        b = empty;

        System.out.println("After Swapping\na is :- " +a);
        System.out.println("b is :- " +b);
        
    // Problem 7 :- Type Conversion
        // Wiedning
        int first = 10;
        double convFirst = first;
        System.out.println("Converted to double" +convFirst);

        // Narrowing
        double convfirst2 = (double) first;
        System.out.println("Converted to double" +convfirst2);

    // Problem 8 :- Comparison
        int x = 5;
        int y = 7;

        System.out.println("x == y :- " +(x == y));
        System.out.println("x != y :- " +(x != y));
        System.out.println("x < y :- " +(x < y));
        System.out.println("x > y :- " +(x > y));
        System.out.println("x <= y :- " +(x <= y));
        System.out.println("x >= y :- " +(x >= y));

    // Problem 9 :- Logical Operator
        boolean hasRegistration = true, hasPaidFees = true;
        System.out.println("Student can attend Class? : " +(hasRegistration && hasPaidFees));

    // Problem 10 :- Simple Bill
        int itemPrice = 30000;
        int itemQuantity = 5;
        int subTotal = itemQuantity * itemPrice;
        int taxAmount = subTotal * (18/100);
        int FinalBill = subTotal + taxAmount;

        System.out.println("Sub Total :- " +subTotal);
        System.out.println("Tax Amount :- " +taxAmount);
        System.out.println("Final Bill :- " +FinalBill);


    }
}
