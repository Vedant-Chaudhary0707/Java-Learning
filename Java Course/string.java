public class string {
    public static void main(String[] args) {
        String firstName = "Shrushti";
        int age = 20;
        String course = new String("Java");

        System.out.println(firstName);
        System.out.println(course);
        System.out.println(firstName.length());
        System.out.println(firstName.charAt(0));
        System.out.println(firstName.toUpperCase());
        System.out.println(firstName.toLowerCase());
        System.out.println(firstName.substring(2));
        System.out.println(firstName.substring(1,4));
        System.out.println(firstName.contains("sh"));
        System.out.println(firstName.equals("Java"));
        System.out.println(firstName.equalsIgnoreCase("Shru"));
        System.out.println(firstName.trim());
        System.out.println(firstName == course);
        System.out.println(firstName.equals(course));

        String message = "Name: " + firstName + ", Age: " + age;
        System.out.println(message); 
    }
}
