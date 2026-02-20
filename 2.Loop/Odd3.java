import java.util.Scanner;
public class Odd3 {
    public static void main(String[] args) {
        int n,sum=0;
        Scanner obj=new Scanner (System.in);
        System.out.print("Enter any number: ");
        n=obj.nextInt();
        for(int i=1;i<=n;i=i+2){
        
            sum=(sum+i); // comment this line ! when you have only odd no.
             
            System.out.println("Sum of Odd no is: "+sum);
            
            obj.close();
        }
    }
}
