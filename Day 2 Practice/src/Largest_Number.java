import java.util.Scanner;

public class Largest_Number {
    public static void main(String[] args) {
        Scanner No = new Scanner(System.in);
        System.out.println("Enter a");
        int a = No.nextInt();
        System.out.println("Enter b");
        int b = No.nextInt();
        if (a>b) {
            System.out.println("Largest Number is ="+a);
        }
        else if (b>a){
            System.out.println("Largest Number is ="+b);
        }
    }
}
