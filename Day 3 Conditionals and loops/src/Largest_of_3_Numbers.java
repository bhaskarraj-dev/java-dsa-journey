import java.util.Scanner;

public class Largest_of_3_Numbers {
    public static void main(String[] args) {
        Scanner No = new Scanner(System.in);
        System.out.println("Enter a");
        int a = No.nextInt();
        System.out.println("Enter b");
        int b = No.nextInt();
        System.out.println("Enter c");
        int c = No.nextInt();
        if (a>b && a>c) {
            System.out.println("Largest Number is ="+a);
        }
        else if (b>a && b>c){
            System.out.println("Largest Number is ="+b);
        }else if (c>a && c>b){
            System.out.println("Largest Number is ="+c);
        }
    }
}