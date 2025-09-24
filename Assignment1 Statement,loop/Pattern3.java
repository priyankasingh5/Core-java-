class Pattern3 {
    public static void main(String[] args) {
        int i, j, rows;
        System.out.println("Enter an integer :");
        rows = new java.util.Scanner(System.in).nextInt();
        for (i = rows; i >= 1; i--) {
            for (j = 1; j <= i; j++) {
                System.out.printf("%d", j);
            }
           System.out.printf("\n");
        }
    
    }
}
