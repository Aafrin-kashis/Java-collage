class one {
    int a=10, b=20;

    void display()
    {
        System.out.println("Value of A is: "+a);
        System.out.println("Value of B is: "+b);
    }
}

class Two extends one {
    void add() {
        System.out.println("Addition is: "+(a+b));
    }
}

class Three extends one {
    void mult () 
    {
        System.out.println("Multiplication is: "+(a*b));
    }
}

class Heirarchical {
    public static void main(String[] args) {
        Two obj1 = new Two();
        Three obj2=new Three();

        obj1.display();
        obj1.add();
        obj2.mult();
    }
}