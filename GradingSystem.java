import java.util.Scanner;

public class GradingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter percentage (0–100): ");
        int percentage = sc.nextInt();

        if (percentage < 0 || percentage > 100) {
            System.out.println("Invalid input! Percentage must be between 0 and 100.");
            return;
        }

        switch (percentage / 10) {
            case 10:
            case 9:  System.out.println("Grade: A"); break;
            case 8:  System.out.println("Grade: B"); break;
            case 7:  System.out.println("Grade: C"); break;
            case 6:  System.out.println("Grade: D"); break;
            default: System.out.println("Grade: F"); 
        }
    }
}
