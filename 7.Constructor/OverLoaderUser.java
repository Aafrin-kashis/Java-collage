import java .util.Scanner;
class Test {
    int a,b;

    Test(int x, int y) {
        a=x;
        b=y;
    }

    void Calc(int x) {
        a=x;
        System.out.println("Square is: "+(a*a));
    }

    void Calc(int x, int y) {
        a=x;
        b=y;
        System.out.println("Addition is "+(a+b));
    }
}

class OverLoaderUser {
    public static void main(String[] args) {
        int a,b;
        Scanner obj=new Scanner(System.in);
        System.out.print("Enter First no: ");
        a=obj.nextInt();

        System.out.print("Enter Second no: ");
        b=obj.nextInt();

        Test t = new Test(a,b);
        t.Calc(a);
        t.Calc(a,b);
        obj.close();
    }
}