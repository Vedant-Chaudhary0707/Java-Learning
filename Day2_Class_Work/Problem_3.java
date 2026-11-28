// Simple menue using switch
public class Problem_3 {
    public static void main(String[] args) {
        int num1 = 5, num2 = 8;
        int input = 4;

        switch (input) {
            case 1:
                System.out.println("Addittion :- " +(num1 + num2));
                break;
            case 2:
                System.out.println("Subtraction :- " +(num1 - num2));
                break;
            case 3:
                System.out.println("Multiplication :- " +(num1 * num2));
                break;
            case 4:
                System.out.println("Division :- " +((float)num1 / (float)num2));
                break;

            default:
                System.out.println("Invalid Option");
                break;
        }
    }
}
