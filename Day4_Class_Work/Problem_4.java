// Use of super

class Parent {

    Parent(int x, int y) {
        System.out.println("Inside parameterised constructor of Parent with values x : " + x + " y : " + y);
    }

    void display() {
        System.out.println("Inside Parent Display");
    }
}

class Child extends Parent{
    

    Child(int x, int y){
        super(x, y);
    }
    @Override
    void display() {
        super.display();
    }

}

public class Problem_4 {

    public static void main(String[] args) {
        Parent obj = new Child(10, 20);
        obj.display();
    }
}
