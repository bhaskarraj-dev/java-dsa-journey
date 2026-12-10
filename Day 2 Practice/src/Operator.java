//Take in two numbers and an operator (+, -, *, /) and calculate the value.(Use if conditions)
import java.util.Scanner;

public class Operator {
    public static void main(String[] args) {
        Scanner No = new Scanner(System.in);
        double a=5;
        double b= 6;
        System.out.println("Enter operator");
        String i = No.next();
        if (i.equals( "+")){
            System.out.println("sum =" + (a+b));
        } else if (i.equals( "-")) {
            System.out.println("sub =" + (a-b));
        } else if (i.equals("*")) {
            System.out.println("mul =" + (a*b));
        } else if (i.equals( "/")) {
            System.out.println("div =" + (a/b));
        }

    }
}
