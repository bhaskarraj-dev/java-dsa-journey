import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner op = new Scanner(System.in);
        int ans = 0;
        while (true) {
            System.out.println("Enter operator");
            char ch = op.next().trim().charAt(0);
            if (ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch == '%') {
                System.out.print("Enter num1 ");
                int num1 = op.nextInt();
                System.out.print("Enter num2 ");
                int num2 = op.nextInt();
                if (ch == '+') {
                    ans = num1 + num2;
                }
                if (ch == '-') {
                    ans = num1 - num2;
                }
                if (ch == '*') {
                    ans = num1 * num2;
                }
                if (ch == '/') {
                    ans = num1 / num2;
                }
                if (ch == '%') {
                    ans = num1 % num2;
                } else {
                    break;
                }
            }
        }
        System.out.println(ans);
    }
}