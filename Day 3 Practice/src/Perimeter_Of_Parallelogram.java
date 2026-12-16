import java.util.Scanner;

public class Perimeter_Of_Parallelogram {
    public static void main(String[] args) {
        Scanner value = new Scanner(System.in);
        System.out.print("Enter base of Parallelogram ");
        double base = value.nextDouble();
        System.out.print("Enter side of Parallelogram ");
        double side = value.nextDouble();
        // Formula: Perimeter = 2 * (base + side)
        double Perimeter = 2 * (base + side);
        System.out.println("Perimeter_Of_Parallelogram " +Perimeter);
    }
}
