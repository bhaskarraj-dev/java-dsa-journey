import java.util.Scanner;

public class Largest_of_3_Numbers_M2 {
    public static void main(String[] args) {
        Scanner No = new Scanner(System.in);
        System.out.println("Enter a");
        int a = No.nextInt();
        System.out.println("Enter b");
        int b = No.nextInt();
        System.out.println("Enter c");
        int c = No.nextInt();
        int max=a;
        if (b>max){
            max=b;
        }
        if (c>max) {
            max=c;
        }
        System.out.println("Largest No. is " +max);
    }
}
