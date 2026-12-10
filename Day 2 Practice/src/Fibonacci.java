import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner no =new Scanner(System.in);
        int n = no.nextInt();
        int r;
        int a=0;
        int b=1;
//        int count=2;
//        while (count<=n) {
//            r =a+b;
//            a=b;
//            b=r;
//            count++;
//        }
        for (int count = 2; count <=n ; count++) {
            r =a+b;
            a=b;
            b=r;
        }
        System.out.println(b);
    }
}
