import java.util.Scanner;

public class Area_Of_Parallelogram {
    public static void main(String[] args) {
        Scanner value = new Scanner(System.in);
        System.out.println("Enter Parallelogram Base");
        double Base = value.nextInt();
        System.out.println("Enter Parallelogram height");
        double height  = value.nextInt();
        // Formula: Area = base * height
        double area=Base*height;
        System.out.println("Area of Parallelogram is "+area);
    }
}
