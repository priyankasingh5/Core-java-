public class C9 {
    public static void main(String[] args) {
         int i,j, n = 5;
        for (i = 1; i <= n; i++) {
            for (j =n-i; j <= n; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
