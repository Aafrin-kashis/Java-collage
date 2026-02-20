 class Test 
{
    int a,b,c;
    void getdata(int x) {
        a = x;
       
    }

    void square() {
        b = a*a;
        System.out.println("Square is: " + b);
    }

    void cube() {
        c = a*a*a;
        System.out.println("Cube is: " + c);
    }
}

public class  SquarCube {
    public static void main(String[] args) {
        Test obj = new Test();
        obj.getdata(5);
        obj.square();
        obj.cube();
    }
}
