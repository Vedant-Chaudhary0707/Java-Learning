// reverse a stringg
public class Problem_12{
    public static void main(String args[]){
        String Demo = "Vedant";
        String empty ="";
        for(int i=0; i<=Demo.length(); i++){
            for(int j = Demo.length()-1; j>= 0; j--){
            empty.charAt(i) = Demo.charAt(j);
            }
        }
    }
}