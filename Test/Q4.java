public class Q4 {

    public static void main(String[] args) {
        int n = 6;
        for (int i = 0; i<n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print("-");
            }
            for (int k =i; k <= i; k++) {
                System.out.print(k+"");
            }

    for (int j =n-1; j >= 1; j--) {
                System.out.print("");
            }
            for (int k = i-1; k >=1; k--) {
                System.out.print(k+"");
            }
             System.out.println();
        }
    }
}

    