import java.util.Scanner;

class DetermineAge {
    public static void main(String s[]) {
        System.out.println("Enetr Age Any three person :");
        int a, b, c;
        Scanner sp = new Scanner(System.in);
        a = sp.nextInt();
        b = sp.nextInt();
        c = sp.nextInt();
        if (a > b) {
            if (a > c) {
                System.out.println(" Old : " + a);
            } else {
                if (b > c) {
                    System.out.println("Young :" + b);
                } else {
                    System.out.println("Undefined..");
                }
            }
        }
    }
}
