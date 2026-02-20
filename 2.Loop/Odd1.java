import java.util.Scanner;
public class Odd1 {
    public static void main(String[] args) {
        int n,sum=0,i=1;
        Scanner obj=new Scanner (System.in);
        System.out.print("Enter any number: ");
        n=obj.nextInt();
        while(i<=n){
        
            sum=(sum+i); // comment this line ! when you have only odd no.
             
            System.out.println("Sum of Odd no is: "+sum);
            i=i+2;
            obj.close();
        }
    }
}
