import java .util.Scanner;
 
public class square {

    public static void main(String[] args)
    {
     int no,b;
     Scanner obj = new Scanner (System.in);
     System.out.println("Enter any no: ");   
     no=obj.nextInt();
     b=no*no;
     obj.close();
     System.out.println("Square is: "+b);
    }
}