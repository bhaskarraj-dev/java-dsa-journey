import java.util.Scanner;

public class FirstSwitchProgram {
    public static void main (String[] arg){
        Scanner in = new Scanner(System.in);
        String fruit = in.next();
        switch (fruit) {
            case "orange":
                System.out.println("Bitter fruit");
                break;
            case "apple":
                System.out.println("a red fruit");
                break;
            case "mango":
                System.out.println("king of fruit");
                break;
            default:
                System.out.println("Enter valid fruit name");
                break;
        }
    }
}
