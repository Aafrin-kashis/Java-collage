import java.util.Scanner;
public class ifelse {
public static void main(String[] args) {
   int sal,b;
   Scanner obj=new Scanner(System.in);
   System.out.println("Enter salary of start: ");
   sal=obj.nextInt();
   if(sal>=10000){
    b=(sal*10)/100;
    sal=sal+b;
   } 
   else {
    b=(sal*5)/100;
    sal=sal+b;
   }
   System.out.println("Updated Salary: "+sal);
   obj.close();
}
}