import java.util.Scanner;

public class ReverseStr {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        String reversed = "";

        /*str.length() - 1 for last character of the string.
        i >= 0 first character tak jayega */
        for(int i=str.length()-1;i>=0;i--)
        {
            reversed+=str.charAt(i);
        }
        System.out.println("Reversed string: " + reversed);
}
}