import java.util.Scanner;
public class Ques1 {
    public static void main(String[] args) {
        int n,i=1;
        
        Scanner obj=new Scanner (System.in);
        System.out.print("Enter any number: ");
        n=obj.nextInt();
        while(i<=n){
            double sum=1.0/i;
            sum=(double) sum+(1/n); 
             
            System.out.println("1/" + i + " = " + sum);
            i++;
            obj.close();
        }
    }
}

