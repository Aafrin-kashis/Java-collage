import java.util.Scanner;
public class Switch {
    public static void main (String args[]) {
        int Roll_no;
        Scanner obj=new Scanner (System.in);
        System.out.print("Enter Roll no: ");
        Roll_no=obj.nextInt();
        switch(Roll_no) {
            case 101: System.out.println("Aafrin");
            break;
            case 102: System.out.println("Aashmin");
            break;
            case 103: System.out.println("Sadhna");
            break;
            default: System.out.println("not valid roll no !");
            obj.close();
        }
    }
}