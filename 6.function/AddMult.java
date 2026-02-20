 class Test 
{
    int a,b,c;
    void getdata(int x, int y) {
        a = x;
        b = y;
    }

    void add() {
        c = a + b;
        System.out.println("Addition: " + c);
    }

    void mult() {
        int d;
        d = a * b;
        System.out.println("Multiplication: " + d);
    }
}

public class  AddMult {
    public static void main(String[] args) {
        Test obj = new Test();
        obj.getdata(5, 10);
        obj.add();
        obj.mult();
    }
}
