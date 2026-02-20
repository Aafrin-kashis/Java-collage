class first {
    void display() {
        System.out.println("First class");
    }
}

class second {
    void show() {
        System.out.println("Second class");
    }
}

class Multiple {
    public static void main(String[] args) {
        first obj1=new first ();
        second obj2=new second();

        obj1.display();
        obj2.show();
    }
}