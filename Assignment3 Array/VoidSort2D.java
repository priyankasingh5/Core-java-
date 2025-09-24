import java.util.Arrays;

    public class VoidSort2D {
        public static void sortRows(int[][] matrix) {
            for (int[] row : matrix) {
                Arrays.sort(row);
            }
        }

        public static void main(String[] args) {
            int[][] matrix = {
                {3, 1, 4},
                {2, 5, 1},
                {6, 3, 2}
            };
            sortRows(matrix);
            for (int[] row : matrix){
                System.out.println(Arrays.toString(row));
            }
}
}