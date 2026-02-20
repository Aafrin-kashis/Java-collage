 class Test {
    int a,b;
    Test () {
        a=10;
        b=20;
    }
    void display () {
        System.out. println("Value of a is: "+a);
        System.out.println("Value of b is: "+b);
    }
}

public class DefaultCons {

    public static void main (String [] args) {
     Test obj= new Test ();
     obj.display();
    }
}
