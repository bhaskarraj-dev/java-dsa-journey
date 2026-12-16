import java.util.Scanner;

public class Perimeter_Of_Circle {
    public static void main(String[] args) {
        Scanner value = new Scanner(System.in);
        System.out.println("Enter radius of circle");
        double r = value.nextInt();
        // Formula: Perimeter = 2 * π * r
        double Perimeter = 2*Math.PI*r;
        System.out.println("Perimeter_Of_Circle "+Perimeter);
    }
}
