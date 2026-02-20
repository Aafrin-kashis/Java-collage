import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
       int n , originalNumber,sum=0;
       
       Scanner obj = new Scanner(System.in);
        System.out.print("Enter a number: ");
        n = obj.nextInt();
         originalNumber = n;

        while (n != 0) {
            int digit = n % 10;        // get last digit
            sum += digit * digit * digit;   // cube and add to sum
            n = n / 10;           // remove last digit
        }

        if (sum == originalNumber) {
            System.out.println(originalNumber + " is an Armstrong number.");
        } else {
            System.out.println(originalNumber + " is not an Armstrong number.");
        }
        obj.close();
    }
}