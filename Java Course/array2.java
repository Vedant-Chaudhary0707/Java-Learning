public class array2 {
    public static void main(String args[]) {
        int[] number = {15,19,29,10,28};
        int sum=0, small=number[0], large=number[0];
        for(int i=0; i<(number.length); i++){
            sum += number[i];
            if(number[i] < small){
                small = number[i];
            }
            if(number[i] > large){
                large = number[i];
            }
        }
        float Avg = sum / (number.length);
        System.out.println("Sum is :- " +sum);
        System.out.println("Average is :- " +Avg);
        System.out.println("Minimum is :- " +small);
        System.out.println("Maximum is :- " +large);
    }
}
