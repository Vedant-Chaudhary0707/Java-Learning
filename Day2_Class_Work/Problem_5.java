// Calculate factorial

public class Problem_5 {

    public static void main(String[] args) {
        int num = 6;
        int fact = 1;
        if (num == 0) {
            System.out.println("The Factorial is :- 1");
        } else {
            for (int i = 1; i <= num; i++) {
                fact *= i;
            }
            System.out.println("The Factorial is :- " + fact);
        }
    }
}
