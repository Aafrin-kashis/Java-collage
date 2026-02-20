public class Star3 {
    public static void main(String[] args) 
    {
        int row=5;
        for(int i=1;i<=row;i++) {
            for(int space=row-i;space>0;space--) {
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++) {
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
}
