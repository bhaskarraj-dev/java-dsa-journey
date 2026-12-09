import java.util.Scanner;

public class SumOfInputsUntilX {
    public static void main(String[] args) {
        Scanner no = new Scanner(System.in);
        int sum = 0;
        while(true){
            System.out.println("Enter no.");
            String  a=no.next();
            if (a.equals("x")){
                return;
            }
        }

    }
}