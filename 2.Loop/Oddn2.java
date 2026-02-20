import java.util.Scanner;
public class Oddn2 {
    public static void main(String[] args) {
        int n,i=1;
        Scanner obj= new Scanner(System.in);
        System.out.print("Enter any number: ");
        n=obj.nextInt();
        do { 
          System.out.println("Odd no is: "+i);
            
           i=i+2; 
        } while (i<=n) ;            
           obj.close();
           
               
    }
}

    
