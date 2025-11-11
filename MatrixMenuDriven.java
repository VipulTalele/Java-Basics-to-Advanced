import java.util.Scanner;

public class MatrixMenuDriven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Choose Operation:");
        System.out.println("1. Print Matrix");
        System.out.println("2. Sum of Two Matrices");
        System.out.println("3. Product of Two Matrices (Element-wise)");
        System.out.println("4. Transpose of Matrix");

        int choice = sc.nextInt();

        switch (choice) {
            case 1: 
            
                System.out.println("Enter Number of Rows: ");
                int rows = sc.nextInt();
                System.out.println("Enter Number of Columns: ");
                int cols = sc.nextInt();

                int matrix[][] = new int[rows][cols];

                System.out.println("Enter Matrix Elements:");
                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        matrix[i][j] = sc.nextInt();
                    }
                }

                System.out.println("Matrix Elements:");
                for (int i = 0; i < rows; i++) {
                    for (int j = 0; j < cols; j++) {
                        System.out.print(matrix[i][j] + " ");
                    }
                    System.out.println();
                }
                break;

            case 2: 

                System.out.println("Enter Number of Rows: ");
                int r = sc.nextInt();
                System.out.println("Enter Number of Columns: ");
                int c = sc.nextInt();

                int a[][] = new int[r][c];
                int b[][] = new int[r][c];
                int sum[][] = new int[r][c];

                System.out.println("Enter Elements of Matrix A:");
                for (int i = 0; i < r; i++) {
                    for (int j = 0; j < c; j++) {
                        a[i][j] = sc.nextInt();
                    }
                }

                System.out.println("Enter Elements of Matrix B:");
                for (int i = 0; i < r; i++) {
                    for (int j = 0; j < c; j++) {
                        b[i][j] = sc.nextInt();
                    }
                }

                for (int i = 0; i < r; i++) {
                    for (int j = 0; j < c; j++) {
                        sum[i][j] = a[i][j] + b[i][j];
                    }
                }

                System.out.println("Sum of Two Matrices:");
                for (int i = 0; i < r; i++) {
                    for (int j = 0; j < c; j++) {
                        System.out.print(sum[i][j] + " ");
                    }
                    System.out.println();
                }
                break;

            case 3: 

                System.out.println("Enter Number of Rows: ");
                int r1 = sc.nextInt();
                System.out.println("Enter Number of Columns: ");
                int c1 = sc.nextInt();

                int A[][] = new int[r1][c1];
                int B[][] = new int[r1][c1];
                int prod[][] = new int[r1][c1];

                System.out.println("Enter Elements of Matrix A:");
                for (int i = 0; i < r1; i++) {
                    for (int j = 0; j < c1; j++) {
                        A[i][j] = sc.nextInt();
                    }
                }

                System.out.println("Enter Elements of Matrix B:");
                for (int i = 0; i < r1; i++) {
                    for (int j = 0; j < c1; j++) {
                        B[i][j] = sc.nextInt();
                    }
                }

                for (int i = 0; i < r1; i++) {
                    for (int j = 0; j < c1; j++) {
                        prod[i][j] = A[i][j] * B[i][j]; // simple element-wise multiplication
                    }
                }

                System.out.println("Product of Two Matrices (Element-wise):");
                for (int i = 0; i < r1; i++) {
                    for (int j = 0; j < c1; j++) {
                        System.out.print(prod[i][j] + " ");
                    }
                    System.out.println();
                }
                break;

            case 4: 

                System.out.println("Enter Number of Rows: ");
                int tr = sc.nextInt();
                System.out.println("Enter Number of Columns: ");
                int tc = sc.nextInt();

                int mat[][] = new int[tr][tc];

                System.out.println("Enter Matrix Elements:");
                for (int i = 0; i < tr; i++) {
                    for (int j = 0; j < tc; j++) {
                        mat[i][j] = sc.nextInt();
                    }
                }

                System.out.println("Transpose of Matrix:");
                for (int i = 0; i < tc; i++) {
                    for (int j = 0; j < tr; j++) {
                        System.out.print(mat[j][i] + " ");
                    }
                    System.out.println();
                }
                break;

            default:
                System.out.println("Invalid Choice!");
        }

        sc.close();
    }
}
