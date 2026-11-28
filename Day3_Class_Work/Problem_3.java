// Rectangle class
class Rectangle{
    int length, breadth;

    float area(int length, int breadth){
        this.length = length;
        this.breadth = breadth;

        float area = this.length * this.breadth;
        return area;
    }

    int perimeter(int length, int breadth){
        this.length = length;
        this.breadth = breadth;
        
        int perimeter = 2 * (this.length + this.breadth);
        return perimeter;
    }

    void display(float area, int perimeter){
        System.out.println("The Area of Rectangle is :- " + area + "\nThe Perimeter pf Rectangle is :- " +perimeter);
    }
}
public class Problem_3 {
    public static void main(String[] args) {
        Rectangle obj = new Rectangle(), obj2 = new Rectangle();
        
        float area = obj.area(20, 15);
        int perimeter = obj.perimeter(20, 15);

        obj.display(area, perimeter);
    }
}
