public class C11 {
    public static void main(String[] args) {
        int i,j,n=5;
        for (i = 1; i <= n; i++) {
            for (j = 1; j <=n; j++)
                if (i % 2 == 1)
                    System.out.print( "*");
                else {
                    System.out.print(i);
                     }
            System.out.println();

        }
    }
}
