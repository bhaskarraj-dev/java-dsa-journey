import java.util.Scanner;

public class Area_Of_Equilateral_Triangle {
    public static void main(String[] args) {
        Scanner value = new Scanner(System.in);
        System.out.println("length of side");
        double s = value.nextInt();
        // Formula: Area = (sqrt(3) / 4) * side^2
        double area = (Math.sqrt(3)/4)*(s*s);
        System.out.println("Area of Triangle is "+area);
    }
}
