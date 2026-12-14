import java.util.Scanner;

public class FirstSwitchProgram {
    public static void main (String[] arg){
        Scanner in = new Scanner(System.in);
        String fruit = in.next();
        switch (fruit) {
            case "orange" -> System.out.println("Bitter fruit");
            case "apple" -> System.out.println("a red fruit");
            case "mango" -> System.out.println("king of fruit");
            default -> System.out.println("Enter valid fruit name");
        }
    }
}
