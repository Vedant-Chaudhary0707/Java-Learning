
public class SuperKeyword {

    public static void main(String[] args) {
        Derived obj = new Derived(10, 20, 30, 40);
        obj.display();
    }
}

class Base {

    Base() {
        System.out.println("Inside Base Default Constructor");
    }

    Base(int x, int y) {
        System.out.println("Inside Base Parameterised Constructor");
    }

    void display() {
        System.out.println("Inside Base Display");
    }
}

class Derived extends Base {

    Derived() {
        System.out.println("Inside Derived Default Constructor");
    }

    Derived(int x, int y, int a, int b) {
        super(a, b);
        System.out.println("Inside Derived Parameterised Constructor");
    }

    void display1() {
        super.display();
        System.out.println("Inside Derived Display");
    }
}
