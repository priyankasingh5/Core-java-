public class C20 {
    public static void main(String[] args) {
        int i, j, n = 5;
        char ch;
        for (i = 0; i <= n; i++) {
            for (j = 0; j <= n; j++) {
                ch = (char) ('A' + j);

                System.out.print((char) (ch - i) + " ");
            }
            System.out.println();
        }
    }
}
