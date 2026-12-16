import java.util.Scanner;

public class subtract_the_product_and_sum_of_digits_of_an_integer {
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);
        System.out.println("Enter Number");
        int n = num.nextInt();
        int product = 1;
        int sum=0;
        while (n>0){
            int rem=n%10;
            product=product*rem;
            sum=sum+rem;
            n=n/10;
        }
        System.out.println(product-sum);
    }
}
