import java.util.Scanner;

public class Area_Of_Rectangle {
    public static void main(String[] args) {
        Scanner value = new Scanner(System.in);
        System.out.println("Enter Rectangle Length");
        double Length = value.nextInt();
        System.out.println("Enter Rectangle width");
        double width  = value.nextInt();
        double area=(Length*width) ;
        System.out.println("Area Of Rectangle is "+area);
    }
}

