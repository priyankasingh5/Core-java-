public class Triangle {
    public static void main(String[] args) {
        // Example triangle represented as a 2D array
        int[][] triangle = {
            {1},
            {2, 3},
            {4, 5, 6},
            {7, 8, 9, 10}
        };

        int totalSum = calculateTriangleSum(triangle);
        System.out.println("The sum of the triangle elements is: " + totalSum);
    }

    public static int calculateTriangleSum(int[][] triangle) {
        int sum = 0;

        // Iterate through each row of the triangle
        for (int i = 0; i < triangle.length; i++) {
            for (int j = 0; j < triangle[i].length; j++) {
                sum += triangle[i][j]; // Add each element to the sum
            }
        }

        return sum;
    }
}
