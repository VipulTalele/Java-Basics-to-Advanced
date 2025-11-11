import java.util.Scanner;

public class ArrayExample {

	public static void main(String[] args) {
		
      Scanner sc = new Scanner(System.in);

      int arr[] = new int[5];

      System.out.println("Enter Five Numbers : ");

      for (int i = 0; i < arr.length; i++){

         arr[i] = sc.nextInt();
      }
      System.out.println("You Entered : ");

      for (int num : arr) {

      	System.out.println(num);
      	
      }
	}
}