class Super 
{
    int x=10;

    void disp() {
        System.out.println("Square: "+(x*x));
    }
}

class Sub extends Super 
{
    int y=10;

    void disp() {
        System.out.println("Square: "+(x*x));
        System.out.println("Cube: "+(y*y*y));
    }
}

class Overriding2 {
    public static void main(String[] args) {
        Sub obj=new Sub();
        obj.disp();
    }
}