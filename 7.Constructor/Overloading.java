class Test {
    int a,b;
    void Calc (int x) {
        a=x;
        System.out.println("Square is: "+(a*a));
    }

    void Calc (int x, int y) {
        a=x;
        b=y;
        System.out.println("Addition is: "+(a+b));
    }
}

class Overloading {

    public static void main (String args[]) {
        Test obj = new Test ();
        obj. Calc (5);
        obj. Calc (10,20);
    }
}