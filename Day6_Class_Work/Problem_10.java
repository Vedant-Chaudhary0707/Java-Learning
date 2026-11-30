// Student Marks Validaton form range 0 -100
import java.util.Scanner;
class InvalidMarksException extends Exception{
    public InvalidMarksException(String message){
        super(message);
    }

}

class MarksValidator{
    static void verify(int marks) throws InvalidMarksException{
        if(marks < 0 || marks > 100){
            throw new InvalidMarksException("Please Enter the valid Marks");
        }
        System.out.println("Entered marks is Valid : " +marks);
    }

    
}

public class Problem_10 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Marks: ");
        int marks = sc.nextInt();
        try{
            MarksValidator.verify(marks);
        } catch(InvalidMarksException e){
            System.out.println(e.getMessage());
        }
    }
}
