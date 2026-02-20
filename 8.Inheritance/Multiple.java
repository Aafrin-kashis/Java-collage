class Student {
    int roll;

    void getroll(int x) {
        roll=x;
    }

    void printroll() {
        System.out.println("Roll no is: "+roll);
    }
}

class Test extends Student {
    int m1, m2;

    void getmarks(int x, int y) {
        m1=x;
        m2=y;
    }

    void printmarks() {
        System.out.println("Marks of 1st sub: "+m1);
        System.out.println("Markse of 2nd sub: "+m2);
    }
}

class Result extends Test {
    int Total;

    void display() {
        Total=m1+m2;
        System.out.println("Total marks: "+Total);
    }
}

class Multiple {
    public static void main(String[] args) {
        Result obj=new Result();
        obj.getroll(101);
        obj.printroll();
        obj.getmarks(86,90);
        obj.printmarks();
        obj.display();
    }
}