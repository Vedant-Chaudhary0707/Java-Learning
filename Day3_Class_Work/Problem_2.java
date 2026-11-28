// Employee details
class Employee{
    int employeeId = 53, salary = 100000;
    String name = "Vedant";

    void display(){
        System.out.println("Employee Details :- \nEmployeeId :- " + employeeId + "\nEmployee Name :- " + name + "\nSalary :- " + salary);

    }
}
public class Problem_2 {
    public static void main(String[] args) {
        Employee obj = new Employee();
        Employee obj2 = new Employee(); 

        obj.display();
    }
    

    
}
