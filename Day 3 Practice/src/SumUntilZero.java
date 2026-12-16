import java.util.Scanner;

public class SumUntilZero {
    public static void main(String[] args) {
        Scanner number = new Scanner(System.in);
        int n = number.nextInt();
        int count = 0;
        while (n != 0){
            count = count+n;
            n=number.nextInt();
        }
        System.out.println(count);
    }
}
