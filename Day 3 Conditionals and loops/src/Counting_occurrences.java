import java.util.Scanner;

public class Counting_occurrences {
    public static void main(String[] args) {
        Scanner EnterNumber = new Scanner(System.in);
        int n= EnterNumber.nextInt();
        int count=0;
        while (n>0){
            int rem = n%10;
            if (rem==3) {
                count++;
            }
            n=n/10;
        }
        System.out.println(count);
    }
}
