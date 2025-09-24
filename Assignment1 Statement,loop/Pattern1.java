import java.util.Scanner;

class Pattern1 {

    public static void main(String[] args) throws java.io.IOException {

        int i, k = 0, space, rows;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no of rows :");
        rows = sc.nextInt();
        for (i = 1; i <= rows; i++, k = 0) {
            for (space = 1; space <= rows - i; space++) {
                System.out.print(" ");
            }
            while (k != 2 * i - 1) {
                System.out.print("*");
                k++;
            }
            System.out.println( );
        }
    }
}
