public class P9 {
    public static void main(String[] args) {
        for (char i = 'A'; i <= 'G'; i++) {
            char x = i;
            for (char j = 'A'; j <= 'G'; j++) {

                System.out.print(x);
                x++;
            }
            System.out.println();
        }
    }
}
