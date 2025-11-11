import java.util.Scanner;

public class EnggMarks {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter marks of 5 subjects: ");

        int ds = sc.nextInt();  

        int oop = sc.nextInt(); 

        int m1 = sc.nextInt(); 

        int eg = sc.nextInt();

        int ch = sc.nextInt();  

        
        int total = ds + oop + m1 + eg + ch;

        
        double avg = total / 5.0;  
        
        System.out.println("Total Marks = " + total);

        System.out.println("Average Marks = " + avg);

        sc.close();
    }
}
