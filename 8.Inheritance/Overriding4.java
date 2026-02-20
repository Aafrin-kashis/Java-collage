import java.util.Scanner;
class Super 
{
    int a,b;

    void disp(int x, int y) {
        a=x;
        b=y;
        System.out.println("Add: "+(a+b));
    }
}

class Sub extends Super 
{

    void disp(int x, int y) {
        a=x;
        b=y;
        System.out.println("Add: "+(a+b));
        System.out.println("Sub: "+(a*b));
    }
}

class Overriding4 {
    public static void main(String[] args) {
        int a,b;
        Scanner obj=new Scanner(System.in);
        System.out.print("Enter first no: ");
        a=obj.nextInt();

        System.out.print("Enter second no: ");
        b=obj.nextInt();
        
        Sub t=new Sub();
        t.disp(a,b);
        obj.close();
    }
}