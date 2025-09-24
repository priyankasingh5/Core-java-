public class Min2DArray {
    public static void main(String[] args) {
        int[][] array2D = { {5, 2, 8}, {1, 9, 4}, {7, 3, 6} };
        int min = array2D[0][0];

        for (int i = 0; i < array2D.length; i++) {
            for (int j = 0; j < array2D[i].length; j++) {
                if (array2D[i][j] < min) {
                    min = array2D[i][j];
                }
            }
        }
        System.out.println("Minimum value: "+min);
    }
}
    

