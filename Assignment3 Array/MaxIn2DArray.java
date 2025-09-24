import java.util.Arrays;
public class MaxIn2DArray {
    public static void main(String[] args) {
        int[][] array = {
            {1, 5, 2},
            {8, 3, 9},
            {4, 7, 6}
        };

        int max = Integer.MIN_VALUE;

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j] > max) {
                    max = array[i][j];
                }
            }
        }

        System.out.println("Maximum value in the 2D array: "+max);
}
}