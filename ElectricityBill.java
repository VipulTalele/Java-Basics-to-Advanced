import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter units consumed: ");
        int units = sc.nextInt();

        if (units < 0) {
            System.out.println("Invalid input!.");
            return;
        }

        int rate;
        if (units <= 100) {
            rate = 5;
        } else if (units <= 200) {
            rate = 6;
        } else if (units <= 300) {
            rate = 7;
        } else {
            rate = 8;
        }

        int bill = units * rate;
        System.out.println("Electricity Bill: " + bill);
    }
}
