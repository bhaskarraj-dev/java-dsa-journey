import java.util.Scanner;

public class PalindromeNumber {
    public static void main(String[] args) {
        Scanner no = new Scanner(System.in);
        int x = no.nextInt();
        int original = x;
        int rem =0;
        while (x>0){
            int r = x%10;
            x=x/10;
            rem=rem*10+r;
        }

        if (rem==original){
            System.out.println(true);
        }else {
            System.out.println(false);
        }

    }
}
