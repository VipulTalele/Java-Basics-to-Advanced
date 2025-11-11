import java.util.Scanner;

public class IncomeTax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter annual income: ");
        double income = sc.nextDouble();

        if (income < 0) {
            System.out.println("Invalid input!.");
            return;
        }

        double tax;
        if (income <= 250000) {
            tax = 0;
        } else if (income <= 500000) {
            tax = 0.05 * income;
        } else if (income <= 1000000) {
            tax = 0.20 * income;
        } else {
            tax = 0.30 * income;
        }

        System.out.println("Income Tax Payable: " + tax);
    }
}
