// Programme for calculating simpleInterest with principle, rate and time
public class Problem_1{
    public static void main(String args[]) {
        int principle = 50000;
        int rate = 6;
        int time = 3;
        
        float simpleInterest = (principle * rate * time) / 100;

        System.out.println("The Simple Interest :- " +simpleInterest);
    }
}