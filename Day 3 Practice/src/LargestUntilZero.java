import java.util.Scanner;

public class LargestUntilZero {
    public static void main(String[] args) {
        Scanner number = new Scanner(System.in);
        int n = number.nextInt();
        int max=0;
        while (n != 0) {
            if (n > max){
                max = n;
            }
            n = number.nextInt();
        }
        System.out.println(max);
    }
}
