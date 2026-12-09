import java.util.Scanner;

public class celsius_to_fahrenheit {
    public static void main(String[] args) {
        Scanner TempInCelsius = new Scanner(System.in);
        System.out.println("Enter temp in celsius");
        float tempC = TempInCelsius.nextFloat();
        float TempF = (tempC*9/5)+32;
        System.out.println("TempF =" + TempF);
    }
}
