import java.util.Scanner;

public class Fibonacchi 
{
    public static void main(String[] args) 
    {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = obj.nextInt();

        int first = 0, second = 1;

        System.out.println("Fibonacci Series: ");
        for(int i = 1; i <= n; i++) 
        {
            System.out.println(first + " "); // 0, 1, 1, 2,
            int next = first + second;  // 0+1=1 , 1+0=1, 
            first = second;    // first=1 , first=1
            second = next;     // second=0 , second=1    
        }
        
       obj.close();
    }
}