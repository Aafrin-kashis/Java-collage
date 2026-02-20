class Test {
    int l,b,A,P;
    Test (int x, int y)
    {
        l=x;
        b=y;
    }

    void area() {
        A=l*b;
        System.out.println("Area is: "+A);
    }

    void peri () {
        P=2*(l+b);
        System.out.println("Perimeter is: "+P);
    }
}

public class Parameterized {

    public static void main (String args[]) {
        Test obj = new Test (10,20);
        obj.area();
        obj.peri();
    }
}