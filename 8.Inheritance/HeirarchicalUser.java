import java.util.Scanner;

class one {
    int a,b;
    void getdata( int x, int y) {
        a=x;
        b=y;
    }

    void display(int x,int y)
    {
      a=x;
      b=y;
        System.out.println("Value of A is: "+a);
        System.out.println("Value of B is: "+b);
    }
}

class Two extends one {
    void add(int x, int y) {
        a=x;
        b=y;
        System.out.println("Addition is: "+(a+b));
    }
}

class Three extends one {
    void mult (int x, int y) 
    {
        a=x;
        b=y;
        System.out.println("Multiplication is: "+(a*b));
    }
}

class HeirarchicalUser {
    public static void main(String[] args) {
        int a,b;
        Scanner obj=new Scanner(System.in);
        System.out.print("Enter first no: ");
        a=obj.nextInt();

        System.out.print("Enter second no: ");
        b=obj.nextInt();

        Two obj1 = new Two();
        Three obj2=new Three();

        obj1.display(a,b);
        obj1.add(a,b);
        obj2.mult(a,b);
        obj.close();
    }
}