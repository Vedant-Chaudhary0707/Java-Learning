// Positive Number validator
import java.util.Scanner;

public class Problem_6 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number");
        int input = sc.nextInt();
        try{
            numberValidator.verify(input);
        } catch (InvalidNumberException e) {
            System.out.println(e.getMessage());
        }
    }
}

class InvalidNumberException extends Exception {
    InvalidNumberException(String message) {
        super(message);
    }
}

class numberValidator {
    static void verify(int number) throws InvalidNumberException {
        if (number < 0) {
            throw new InvalidNumberException("Please provide a positive number.");
        }
        System.out.println("Valid number:- " +number);
    }
}
