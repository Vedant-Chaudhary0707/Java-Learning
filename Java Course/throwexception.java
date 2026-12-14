public class throwexception {
    public static void main(String[] args) {
        int age = 9;
        if(age < 10){
            throw new IllegalArgumentException("Age must be 10 or above");
        }
    }
}
