import java.util.Scanner;
public class elseif {
    public static void main(String[] args) {
        int a,b,c,greatest;
        Scanner obj=new Scanner (System.in);
        System.out.print("Enter First no: ");
        a=obj.nextInt();
        System.out.print("Enter Second no: ");
        b=obj.nextInt();
        System.out.print("Enter Third no: ");
        c=obj.nextInt();
        if(a>b && a>c) {
            greatest=a;
        } else if(b>a && b>c) {
            greatest=b;
        } else {
            greatest=c;
        }
        System.out.println("Greatest no is: "+greatest);
        obj.close();
    }
}