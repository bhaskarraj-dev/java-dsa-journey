import java.util.Scanner;

public class Area_of_circle {
    public static void main(String[] args) {
        Scanner value = new Scanner(System.in);
        System.out.println("Enter Radius of Circle");
        int radius = value.nextInt();
        double area=Math.PI*radius*radius;
        System.out.println("Area of circle is "+area);
    }
}
