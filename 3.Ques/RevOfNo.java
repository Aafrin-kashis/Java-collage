import java.util.Scanner;
public class RevOfNo {
    public static void main (String args []) {
        int n,t,rev=0;
        Scanner obj= new Scanner(System.in);
        System.out.println("Enter any no: ");
        n=obj.nextInt();

        while(n!=0) 
        {
            t=n%10;
            rev=rev*10+t;
            n=n/10;
        }
        System.out.println("reverse no is: "+rev);
        obj.close();
    }
}