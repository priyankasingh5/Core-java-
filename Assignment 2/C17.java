public class C17 {
    public static void main(String[] args) {
        int i, j, n = 5;
        char ch;
        for (i = 4; i >= 0; i--) {
            ch = (char) ('A' + i);
            for (j = 0; j <= n; j++) {
                System.out.print((char) (ch + j) + " ");
            }
            System.out.println();
        }
    }
}
