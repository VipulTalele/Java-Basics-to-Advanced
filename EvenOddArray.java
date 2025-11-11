
import java.util.Scanner;
public class EvenOddArray{
	
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

	    System.out.println("Size Of array : ");
        int n = sc.nextInt();
		int arr[] = new int[n];

		System.out.println("Enter "+ n + " Elements.");

		for (int i = 0; i < n; i++){
			arr[i] = sc.nextInt();
		}

	    System.out.println("Even Numbers : ");

	    for (int num : arr) {

	    	if (num % 2 == 0){
	    		System.out.println(num);
	    	}
	    	
	    }

	    System.out.println("Odd Numbers : ");

	    for (int num : arr) {
	    	if (num % 2 != 0){
	    		System.out.println(num);
	    	}
	    	
	    }
	}
}