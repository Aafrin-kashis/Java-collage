import java.util.Scanner;
public class Oddn3 {
    public static void main(String[] args) {
        int n;
        Scanner obj= new Scanner(System.in);
        System.out.print("Enter any number: ");
        n=obj.nextInt();
        for(int i=1;i<=n;i=i+2){
        
           
             
            System.out.println("Odd no is: "+i);
            
            obj.close();
        }
    }
}

    
