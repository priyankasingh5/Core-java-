
import java.io.IOException;

class ThrowsDemo {

    // Method with parameters
    int div(int x, int y) throws ArithmeticException {
        return x / y;
    }

    public static void main(String... args) throws IOException {
        int a = 10;
        int b = 2;

        ThrowsDemo d = new ThrowsDemo();
        try {
            int z = d.div(a, b);
            System.out.println("Result: " + z);
        } catch (ArithmeticException e) {
            System.out.println("Division by zero is not allowed!");
        }
    }
}
/*Result: 5 */