// String to int
import java.util.Scanner;
public class Problem_3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String Number");
        String input = sc.nextLine();

        try {
            int number = Integer.parseInt(input);
            System.out.println(number);
        } catch (NumberFormatException e) {
            System.out.println("Please provide digits only.");
        } finally {
            System.out.println("Input processing finished.");
        }
    }    
}
