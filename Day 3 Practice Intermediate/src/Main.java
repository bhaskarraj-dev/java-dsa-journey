//LC 1342. Number of Steps to Reduce a Number to Zero
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner no = new Scanner(System.in);
        int n = no.nextInt();
        int count = 0;
        while (n != 0){
            if (n%2 == 0){
                n=n/2;
                count++;
            } else {
                n=n-1;
                count++;
            }
        }
        System.out.println(count);
    }
}