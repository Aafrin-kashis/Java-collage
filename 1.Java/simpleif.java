import java . util.Scanner;
public class simpleif {

    public static void main (String args[])
    {
        int sal,b;
        Scanner obj = new Scanner (System.in);
        System.out.println("\n Salary of start ");
        sal=obj.nextInt();
        if(sal>=10000) {
        b=(sal*10)/100;
        sal=sal+b;
        obj.close();
        }
        System.out.println("Updated salary: "+sal);
    }
}