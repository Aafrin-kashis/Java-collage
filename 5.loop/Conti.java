public class Conti {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                continue; 
            }
            System.out.println("no is: " + i);
        }
        System.out.println("Loop ended.");
    }
}
