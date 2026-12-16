import java.util.Scanner;

public class Area_of_Triangle {
    public static void main(String[] args) {
        Scanner value = new Scanner(System.in);
        System.out.println("Enter Triangle Base");
        double Base = value.nextInt();
        System.out.println("Enter Triangle height");
        double height  = value.nextInt();
        double area=(Base*height) / 2;
        System.out.println("Area of Triangle is "+area);
    }
}
