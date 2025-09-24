import java.util.Scanner;

public class OneMatrixSum {
    public static void main(String[] args) {
        int a[][] = new int[2][2];
        int b[][] = new int[2][2];
        Scanner s = new Scanner(System.in);
        System.out.print("Enetr First matrix");
        for (int i = 0; i < 2; i++)// row
        {
            for (int j = 0; j < 2; j++)// column
            {
                a[i][j] = s.nextInt();
            }
        }
        System.out.print("Enter second Matrix");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                b[i][j] = s.nextInt();
            }
        }
        System.out.print("First Matrix:\n");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.print("\n");
        }
        System.out.print("Second Matrix:\n");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(b[i][j] + " ");
            }
            System.out.print("\n");
        }

        // sum of matrix
      int sum=0;
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                sum += a[i][j] + b[i][j];
            }
        }
        System.out.print(sum);
    }
}