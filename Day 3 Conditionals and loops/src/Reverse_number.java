import java.util.Scanner;
 public class Reverse_number {
    public static void main(String[] args) {
        Scanner EnterNumber = new Scanner(System.in);
        int n= EnterNumber.nextInt();
        int count=0;
// Method First
//        while (n != 0){
//            int rem = n%10;
//            System.out.print(rem);
//            n=n/10;
//            count++;
//        }

// Method Second
        while (n!=0){
            int rem = n%10;
            count=count*10+rem;
            n=n/10;
        }
            System.out.print(count);

    }
}
