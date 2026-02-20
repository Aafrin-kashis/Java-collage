import java.util.Scanner;
public class grade {
    public static void main(String[] args) {
        int marks;
        char grade;
        Scanner obj=new Scanner(System.in);
        System.out.print("Enter marks: ");
        marks=obj.nextInt();
        if(marks>=85) {
            grade='A';
        } else if (marks>=75) {
            grade='B';
        } else if (marks>=65) {
            grade='C';
        } else {
            grade='D';
        }
        System.out.println("Grade is: "+grade);
        obj.close();
    }
}