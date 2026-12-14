// Multiple CAtch Block 
public class MultipleCatchBlock {
    public static void main(String[] args) {
        try {
            int[] values = {10,20};
            System.out.println(values[3]);
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid Array Position");
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot Divide by Zero");
        } 
        catch(Exception e){
            System.out.println("Some other Problem Occurred");
        } 

    }
}
