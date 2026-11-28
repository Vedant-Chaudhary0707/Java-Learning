// Sum of first N natural Numbers
public class Problem_4 {
    public static void main(String[] args) {
        int N = 5;
        int sum = 0;
        for(int i = 1; i<=N; i++){
            sum += i;
        }
        System.out.println("Sum of N natural Numbers is " +sum);
    }
}
