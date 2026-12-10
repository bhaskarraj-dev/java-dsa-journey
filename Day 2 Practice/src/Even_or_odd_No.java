//Write a program to print whether a number is even or odd, also take input from the user.
import java.util.Scanner;

public class Even_or_odd_No {
    public static void main(String[] args) {
        Scanner no = new Scanner(System.in);
        System.out.println("Enter no.");
        if (no.nextInt()%2==0){
            System.out.println("even number");
        }
        else {
            System.out.println("odd number");
        }

    }
}
