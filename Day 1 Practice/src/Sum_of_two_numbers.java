//Take two numbers and print the sum of both.
import java.util.Scanner;

public class Sum_of_two_numbers {
    public static void main(String[] args) {
        System.out.println("Enter 1st no.");
        Scanner first = new Scanner(System.in);
        int a= first.nextInt();
        System.out.println("Enter 2nd no.");
        Scanner second = new Scanner(System.in);
        int b = second.nextInt();
        int sum = a+b;
        System.out.println("sum = "+ sum);
    }
}