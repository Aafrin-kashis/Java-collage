import java .util.Scanner;
public class eo {
    public static void main(String[] args) {
        int n;
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter any number: ");
        n=obj.nextInt();
        if(n%2==0) {
            System.out.println("number is even: "+n);
        } else {
            System.out.println("number is odd: "+n);
            obj.close();
        }
    }
}