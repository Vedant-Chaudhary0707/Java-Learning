import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo{
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();

        names.add("Vedant");
        names.add("Rahul");
        names.add("Nishant");
        names.add("Vedant"); // Duplicate is allowed

        System.out.println(names);
        System.out.println("First: "+names.get(0));
        System.out.println("Size: "+names.size());

        names.set(1, "Ketan");
        names.remove("Nishant");
        System.out.println(names);
        System.out.println("Has Vedant? " +names.contains("Vedant"));
    }
}