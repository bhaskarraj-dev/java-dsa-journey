//Write a program to input principal, time, and rate (P, T, R) from the user and find Simple Interest.
import java.util.Scanner;
import java.util.logging.SocketHandler;

public class Simple_Interest {
    public static void main(String[] args) {
        Scanner SI = new Scanner(System.in);
        System.out.println("Enter Principle");
        float a = SI.nextInt();
        System.out.println("Enter Rate");
        float b = SI.nextInt();
        System.out.println("Enter Time");
        float c = SI.nextInt();
        float S = (a*b*c)/100;
        System.out.println("Simple Intrest =" +S);
    }
}
