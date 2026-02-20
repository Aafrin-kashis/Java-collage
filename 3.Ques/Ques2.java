import java.util.Scanner;
public class Ques2
{
 public static void main(String[] args) 
 {
    int i=1,n;
    double s=0;
    Scanner obj =new Scanner(System.in);
    System.out.print("Enter the value of n: ");

    n=obj.nextInt();
    for(i=1; i<=n; i=i+2)
    {
     s=(double)i/(i+1);
     System.out.println("Sum of series is : "+s);
    }
    obj.close();
  }   
}
