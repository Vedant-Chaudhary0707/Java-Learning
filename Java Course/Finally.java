public class Finally {
    public static void main(String[] args) {
        try {
            System.out.println("Opening Exception");
            int answer = 10 / 2;
            System.out.println(answer);
        } catch (ArithmeticException e) {
            System.out.println("Calculation Failed");
        } finally {
            System.out.println("Cleanup Step");
        }
    }
}
