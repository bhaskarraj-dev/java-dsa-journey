import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);
        System.out.print("Enter unit ");
        double unit = n.nextDouble();
        double TotalBill = 0;
        if (unit<0){
            System.out.println("invalid input");
        } else if (unit > 0 && unit <= 100) {
            TotalBill = unit * 5;
        } else if (unit > 100 && unit <= 200) {
            TotalBill = (unit - 100) * 7+100*5;
        } else if (unit > 200 && unit <= 300) {
            TotalBill = (unit - 200) * 10+100*5+100*7;
        } else if (unit > 300) {
            TotalBill = (unit - 300) * 15 + 100*5+100*7+100*10;
        }
        System.out.println(TotalBill);
    }
}