class first {
    int a,b,s;
    void getdata (int x, int y) {
       a=x;
       b=y;
    }
    void add() {
        s=a+b;
        System.out.println("Sum is: "+s);
    }
}

class second {
    int c,d,m;
    void getnum(int u,int v) {
        c=u;
        d=v;
    }
    void mult() {
        m=c*d;
        System.out.println("Multiplication is: "+m);
    }
}

public class Multiple3 {
    public static void main(String[] args) {
        first obj1=new first();
        second obj2=new second();

        obj1.getdata(6,8);
        obj2.getnum(3,4);

        obj1.add();
        obj2.mult();
    }
}