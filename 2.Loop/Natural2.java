import java.util.Scanner;
class Natural2 {
    public static void main(String[] args) {
        int i=1,s=0,n;
        Scanner obj=new Scanner(System.in);
        System.out.print("\n Enter any number: ");
        n=obj.nextInt();

        do { 
           s=s+i;
           i++; 
        } while (i<=n);
        System.out.println("Sum of Series is: "+s);
        obj.close();
    }
}