// search ellemnt in the array
public class Problem_9{
    public static void main(String[] args) {
        int[] arr = {2,4,5,6,34,2,5};
        int target = 5;
        for(int i=0; i < arr.length; i++){
            if(target == arr[i]){
                System.out.println("The Target found " + arr[i] + "at Index = " +i);
            }
          
        }
    }
}
