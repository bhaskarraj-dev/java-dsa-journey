import java.util.Scanner;

public class factors_of_number {
    public static void main(String[] args) {
        Scanner number = new Scanner(System.in);
        int n = number.nextInt();
        int i=1;
        int rem=1;
        while (i<=n){
            if (n%i==0){
                System.out.println(i);
            }
            i++;
        }
    }
}
