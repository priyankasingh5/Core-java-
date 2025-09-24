// Source code is decompiled from a .class file using FernFlower decompiler.
public class Pattern12 {

    public static void main(String[] var0) {
        byte var1 = 6;

        int var2;
        int var3;
        for (var2 = var1 / 2; var2 <= var1; var2 += 2) {
            for (var3 = 1; var3 < var1 - var2; var3 += 2) {
                System.out.print(" ");
            }

            for (var3 = 1; var3 <= var2; ++var3) {
                System.out.print("*");
            }

            for (var3 = 1; var3 <= var1 - var2; ++var3) {
                System.out.print(" ");
            }

            for (var3 = 1; var3 <= var2; ++var3) {
                System.out.print("*");
            }

            System.out.println();
        }

        for (var2 = var1; var2 >= 1; --var2) {
            for (var3 = var2; var3 < var1; ++var3) {
                System.out.print(" ");
            }

            for (var3 = 1; var3 <= 2 * var2 - 1; ++var3) {
                System.out.print("*");
            }

            System.out.println();
        }

    }
}
