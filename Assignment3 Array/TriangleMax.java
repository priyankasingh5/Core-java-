import java.util.Scanner;

public class TriangleMax {
    public static void main(String[] args) {
        int a[][] = new int[3][3];
        Scanner r = new Scanner(System.in);
        System.out.println("Enetr a Mtrix");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                a[i][j] = r.nextInt();
            }
        }
        System.out.print("First Matrix:\n");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.print("\n");
        }

        int max = Integer.MIN_VALUE;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j <i; j++) {
                if (a[i][j] > max) {
                    max = a[i][j];
                }
            }
        }
        System.out.println("Maximum element in the upper triangle: " + max);
    }
}
