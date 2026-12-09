//Take a number as input and print the multiplication table for it.
import java.util.Scanner;

public class multiplication_table {
    public static void main(String[] args) {
        System.out.println("Enter no.");
        Scanner no = new Scanner(System.in);
        int a = no.nextInt();
        {
            for (int i=1; i<=10;i++){
                System.out.println(a*i);
            }
        }
    }
}
