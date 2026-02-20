class first {
    String name;
    void getdata (String n) {
        name=n;
        System.out.println("Student name is: "+name);
    }
}

class second {
    int RollNo;
    void getroll(int r) {
        RollNo=r;
        System.out.println("rollno is: "+RollNo);
    }
}

class Multiple2 {
    public static void main(String[] args) {
        first obj1=new first();
        second obj2=new second();

        obj1.getdata("Aafrin");
        obj2.getroll(18);
    }
}