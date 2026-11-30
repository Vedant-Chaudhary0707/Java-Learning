// Multileve Inheritance
class Person{
    void display(String name){
        System.out.println("Full Details :- \nName :- " +name);
    }
}

class Employee extends Person{
    void port(String name){
        super.display(name);
    } 
    void display(int salary, int EmpID, String name){
        super.display(name);
        System.out.println("Salary :- " + salary + "\nEmployee ID :- " +EmpID);
    }
}

class Manager extends Employee{
    @Override 
    void display(int salary, int ManagerID, String name){
        super.port(name);
        System.out.println("Salary :- " + salary + "\nManagerID :- " + ManagerID);
    }
}

public class Problme_3 {
    public static void main(String[] args) {
        Manager obj = new Manager();
        obj.display(10000000, 10, "Vedant");
        Employee obj2 = new Employee();
        obj2.display(20000000, 7, "Vedant Chaudhary");
    }
}
