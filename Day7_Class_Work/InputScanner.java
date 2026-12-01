import java.util.Scanner;

public class InputScanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Full Name: ");
        String name = sc.nextLine();

        System.out.println("Enter Age: ");
        int age = sc.nextInt();

        System.out.println("Enter Percentage");
        double Percentage = sc.nextDouble();

        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("Percentage: "+Percentage);

        sc.close();
    }
}
