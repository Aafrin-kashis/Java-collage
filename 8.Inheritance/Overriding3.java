class Super 
{
    int x=10;
    int y=20;

    void disp() {
        System.out.println("Addition is: "+(x+y));
    }
}

class Sub extends Super 
{
    int a=5;
    int b=7;

    void disp() {
        System.out.println("Addition is: "+(x+y));
        System.out.println("Multiplication is: "+(a*b));
    }
}

class Overriding3 {
    public static void main(String[] args) {
        Sub obj=new Sub();
        obj.disp();
    }
}