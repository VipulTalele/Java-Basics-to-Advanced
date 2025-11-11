import java.util.Scanner;

public class CheckNumber{

	 public static void main(String[] args) {
	 	
	 	Scanner sc = new Scanner(System.in);

	 	System.out.print("Enter Number :");

		int num = sc.nextInt();

	 	if(num > 0){

	 		System.out.println("Number is positive :"+num);
	 	}

	 	else if(num < 0 ){

	 		System.out.println("Number is Negative :"+num);
	 	}

	 	else{

	 		System.out.println("Number is Zero ");
	 	}
	 }
}