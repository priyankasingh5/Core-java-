import java.util.Scanner;

class Choice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String choice;

        do {
            // Input two numbers
            System.out.print("Enter first number: ");
            int a = sc.nextInt();

            System.out.print("Enter second number: ");
            int b = sc.nextInt();

            // Calculate and display sum
            int sum = a + b;
            System.out.println("Sum of two numbers: " + sum);

            // Clear the input buffer
            sc.nextLine();

            // Ask for choice
            System.out.print("Do you want to run again? (Yes/No): ");
            choice = sc.nextLine();

        } while (choice.equalsIgnoreCase("yes"));

        System.out.println("Program terminated....");
       
    }
}
