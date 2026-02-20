import java.util.Scanner;
public class SumOfDigit {
    public static void main (String args[]) {
        int n,sum=0,digit;
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter the digits: ");
         n=obj.nextInt();

        while(n!=0) {
            digit=n%10;
            sum=sum+digit;
            n=n/10;
        }
        System.out.println("Sum of digits = "+sum);
        obj.close();
    }
}