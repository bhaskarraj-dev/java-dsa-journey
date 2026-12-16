import java.util.Scanner;

public class Perimeter_Of_Rectangle {
    public static void main(String[] args) {
        Scanner value = new Scanner(System.in);
        System.out.print("Enter length of rectangle ");
        double length = value.nextDouble();
        System.out.print("Enter width of rectangle ");
        double width = value.nextDouble();
        // Formula: Perimeter = 2 * (length + width)
        double Perimeter = 2 * (length + width);
        System.out.println("Perimeter_Of_rectangle " +Perimeter);
    }
}
