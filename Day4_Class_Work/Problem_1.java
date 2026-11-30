// Person and Student Inheritance
class Person{
    String name = "Vedant";
    int age = 20;

    Person() {
        System.out.println("Inside Person Default Constructor");
    }

    void display(){
        System.out.println("Info : \nName:- " + name + "\nAge :- " +age);
    }
}

class Student extends Person{
    int rollNumber = 10;
    String branch = "Computer";
    Student() {
        System.out.println("Inside Student Default Comstructor");
    }
    @Override 
    void display(){
        super.display();
        System.out.println("rollNumber :- " + rollNumber + "\nBranch :- " +branch);
    }
}

public class Problem_1 {
    public static void main(String[] args) {
        Person obj = new Student();
        obj.display();    
    }
}
