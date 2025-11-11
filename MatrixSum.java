import java.util.Scanner;

public class MatrixSum {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Rows : ");
		int rows = sc.nextInt();

		System.out.println("Enter Columns : ");
		int cols = sc.nextInt();

		int A[][] = new int[rows][cols];

		System.out.println("Matrix [A] : ");

		for (int i = 0; i < rows; i++ ) {
			for(int j = 0; j < cols; j++){
				A[i][j] = sc.nextInt();
			}
			
		}
		System.out.println("Transpose Matrix [A] : ");

		for (int i = 0; i < rows; i++ ) {
			for(int j = 0; j < cols; j++){
				System.out.print(A[j][i] + " ");
			}
			System.out.println();
		}
		sc.close();
	}
}