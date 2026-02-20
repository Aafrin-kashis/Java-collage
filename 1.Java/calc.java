import java.util.Scanner;
public class calc {
    public static void main(String[] args) {
        int a,b,choice;
        Scanner obj=new Scanner (System.in);
        System.out.print("Enter First no: ");
        a=obj.nextInt();
        System.out.print("Enter Second no: ");
        b=obj.nextInt();
        System.out.print("Enter your choice ");
        choice=obj.nextInt();
        switch(choice) {
            case 1: System.out.println("Addition is: "+a+b);
            break;
            case 2: System.out.println("Substraction is: "+(a-b));
            break;
            case 3: System.out.println("Multiplication is: "+a*b);
            break;
            case 4: System.out.println("Division is: "+a/b);
            break;
            default: System.out.println("Not valid command !");
            obj.close();
        }
    }
}