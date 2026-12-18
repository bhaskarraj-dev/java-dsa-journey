import java.util.Scanner;

public class NestedSwitch {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int empID = in.nextInt();
        String Department = in.next();
        switch (empID) {
            case 1 -> System.out.println("Bhaskar");
            case 2 -> System.out.println("kunal");
            case 3 -> {
                System.out.println("enter emp 3");
                switch (Department) {
                    case "IT" -> System.out.println("IT department");
                    case "Management Department" -> System.out.println("management department");
                    default -> System.out.println("no valid department entered");
                }
            }
            default -> System.out.println("Enter correct empID");

//        }switch (empID){
//            case 1: System.out.println("Bhaskar");
//                break;
//                case 2:
//                System.out.println("kunal");
//                break;
//            case 3:
//                System.out.println("enter emp 3");
//                switch (Department){
//                    case "IT":
//                        System.out.println("IT department");
//                        break;
//                        case "Management Department":
//                        System.out.println("management department");
//                        break;
//                    default:
//                        System.out.println("no valid department entered");
//                }break;
//            default:
//                System.out.println("Enter correct empID");
        }
        }
}
