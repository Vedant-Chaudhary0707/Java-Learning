// Given marks from 0 to 100, print a grade using else-if ladder. Define and document your grade ranges.
// 18 - 20 :- Grade 'E'
// 21 - 40 :- Grade 'D'
// 41 - 60 :- Grade 'C'
// 61 - 80 :- Grade 'B'
// 81 - 100 :- Grade 'A'
public class Problem_2 {
    public static void main(String[] args) {
        int marks = 56;
        if (18<=marks && marks<=20) {
            System.out.println("Grade E");
        }
        if(21<=marks && marks<=40){
            System.out.println("Grade D");
        }
        if(41<=marks && marks<=60){
            System.out.println("Grade C");
        }
        if(61<=marks && marks<=80){
            System.out.println("Grade B");
        }
        if(81<=marks && marks<=100){
            System.out.println("Grade A");
        }
    }
}
