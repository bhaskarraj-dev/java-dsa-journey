import java.util.Scanner;

public class Area_Of_Isosceles_Triangle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the length of the equal side (a): ");
        double a = scanner.nextDouble();
        System.out.print("Enter the length of the base (b): ");
        double b = scanner.nextDouble();
        // Check triangle inequality condition (2a > b)
        if (2*a > b) {
            // Formula: (b / 4) * sqrt(4 * a^2 - b^2)
            double area = (b/4) * Math.sqrt((4*a*a)-(b*b));
            System.out.printf("Area of the isosceles triangle: %.2f%n", area);
        } else {
            System.out.println("Invalid dimensions: Twice the equal side must be greater than the base.");
        }
    }
}