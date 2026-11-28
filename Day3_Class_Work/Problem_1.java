// Student Class
class Student{
    String name, branch;
    int rollNumber;

    void assign(String name, String branch, int rollNumber){
        this.name = name;
        this.branch = branch;
        this.rollNumber = rollNumber;
    }

    void display(){
        System.out.println("Student Details :- \nName:- " + name + "\nBranch :- " + branch + "\nRoll Number :- " +rollNumber);
    }
}
public class Problem_1{
    public static void main(String[] args) {
        Student obj = new Student();
        Student obj2 = new Student();

        obj.assign("Vedant", "Computer", 10);
        obj.display();
    }
}