import java.util.Scanner;

public class Case_Check {
    public static void main(String[] args) {
        Scanner c = new Scanner(System.in);
        char ch = c.next().trim().charAt(0);
        if (ch>='a' && ch<='z'){
            System.out.println("LowerCase");
        }
        else {
            System.out.println("UpperCase");
        }
    }
}
