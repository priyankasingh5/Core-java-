
public class Continue {
    //Program to calculate the sum of numbers(10 numbers max)
//If the user enters a negative number , it's not added to the result

    public static void main(String[] args) {
        int i;
        double number, sum = 0.0;
        for (i = 1; i <= 10; i++) {
            System.out.println("Enter the number :");
            number = new java.util.Scanner(System.in).nextInt();
            if (number < 0.0) {
                continue;
            }
            sum += number;
        }
        System.out.println("The sum of numbers are = " + sum);
    }
}
