public class C4 {
    public static void main(String[] args) {
        int i, j, n = 5, k = 1;
        for (i = 1; i <= n; i++) {
            for (j = 1; j <= n; j++) {
                System.out.print(k + " ");
                if (k == 1)
                    k--;
                else if (k == 0)
                    k++;
            }
            System.out.println();

        }

    }
}
