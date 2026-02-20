import java.util.Scanner;
public class Oddn1 {
    public static void main(String[] args) {
        int n,i=1;
        Scanner obj= new Scanner(System.in);
        System.out.print("Enter any number: ");
        n=obj.nextInt();
        while (i<=n) {
            System.out.println("Odd no is: "+i);
            
           i=i+2; 
           obj.close();
        }
        
                   
     }
}

    
