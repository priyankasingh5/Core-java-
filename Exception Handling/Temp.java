class Temp {

    public static final char[] X = new char[10]; // properly initialized

    public static void main(String[] args) {
        try {
            int x = 10 / 2; // ✅ no division by zero
            System.out.println(x);
            System.out.println("This will be printed");
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public char[] x;

    public void show(int i) {
        System.out.println("show() method called with: " + i);
    }
}
/*5
This will be printed */