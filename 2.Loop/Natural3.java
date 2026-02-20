import java.util.Scanner;
class Natural3
 
{
    public static void main(String[] args) 
    {
        int s=0,n;
        Scanner obj=new Scanner(System.in);
        System.out.print("Enter any number: ");
        n=obj.nextInt();

        for(int i=1;i<=n;i++) {
            s=s+i;
         System.out.println("Sum of Series is: "+s);
         obj.close();
        }
    }
}