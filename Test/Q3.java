
public class Q3 {

    public static void main(String[] args) {
        int i, j, k, n = 5;
        for (i = 1; i <= n; i++) {
            for (j = 1; j <= i; j++) {
                System.out.print(j);
            }
            for (k = 4; k >= i; k--) {
                System.out.print("-");
            }
              for (k = 4; k >= i; k--) {
                System.out.print("-");
            }
             for (j=i; j>=1;j--) {
                System.out.print(j);
            }
           
            System.out.println();
        }

    }
}
