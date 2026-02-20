 class Test {
    int a,b,l;;
    void getdata (int x, int y) {
       l=x;
       b=y;
    }
    void area() {
        a=l*b;
        System.out.println("Area is: "+a);
    }

    void peri() {
        int P;
        P=2*(l+b);
        System.out.println("Perimeter is: "+P);
    }
}


class AreaPeri 
{
    public static void main(String[] args) 
    {
        Test obj=new Test();
        obj.getdata (10,20);
        obj.area();
        obj.peri();
    }
}