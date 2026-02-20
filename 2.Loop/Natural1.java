import java.util.Scanner;

public class Natural1 {
   public static void main(String[] args) {
       int i=1,sum=0,n;
       Scanner obj=new Scanner(System.in) ;
       System.out.print("\nEnter any number: ");
       n=obj.nextInt();
      while(i<=n) {
        sum=sum+i;
        i++;
      }
      System.out.println("Sum of natural no is: "+sum);
      obj.close();
   } 
}