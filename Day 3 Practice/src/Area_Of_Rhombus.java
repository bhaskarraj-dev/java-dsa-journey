import java.util.Scanner;

public class Area_Of_Rhombus {
    public static void main(String[] args) {
        Scanner value = new Scanner(System.in);
        System.out.println("length of diagonal 1");
        double d1 = value.nextInt();
        System.out.println("length of diagonal 2");
        double d2  = value.nextInt();
        // Formula: Area = (d1 * d2) / 2
        double area=(d1*d2) / 2;
        System.out.println("Area of rhombus is "+area);
    }
}
