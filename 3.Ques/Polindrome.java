import java.util.Scanner;
public class Polindrome {
    public static void main (String args[]) {
        int n,t,rev=0,p;
        Scanner obj=new Scanner (System.in);
        System.out.print("Enter any number:" );
        n=obj.nextInt();
        p=n;
        
        while(n!=0) {
            t=n%10;
            rev=rev*10+t;
            n=n/10;
        }

        if(rev==p) 
        {
            System.out.println("Number is polindrome");
        } else {
           System.out.println("Number is not polindrome"); 
        }
        obj.close();
    }
}