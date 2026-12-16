import java.util.Scanner;

public class Perimeter_Of_Equilateral_Triangle {
    public static void main(String[] args) {
        Scanner value = new Scanner(System.in);
        System.out.println("Enter side");
        double s = value.nextInt();
        // Formula: Perimeter = 3 * side
        double Perimeter = 3*s;
        System.out.println("Perimeter_Of_Equilateral_Triangle "+Perimeter);
    }
}
