import java.util.Scanner;

public class FactorialNumber {
    public static void main(String[] args) {
        Scanner fact = new Scanner(System.in);
        System.out.print("Enter Number ");
        long n = fact.nextLong();
        long factorial =1;
        while(n>0){
            factorial = factorial*n;
            n = n-1;
        }
        System.out.println(factorial);
    }
}
