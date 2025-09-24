
import java.util.Scanner;

public class ClassLevelArray {

    // int z[]=new int [10];
    // int z[]={10,20,30};
    int z[];

    public static void main(String[] args) {
        System.out.println("Enetr the size of array");
        int x1 = new Scanner(System.in).nextInt();
        ClassLevelArray ol = new ClassLevelArray();
        ol.z = new int[x1];
        Class c = ol.z.getClass();
        System.out.println(c.getName());
        for (int i = 0; i < ol.z.length; i++) {
            ol.z[i] = new Scanner(System.in).nextInt();
        }
        for (int i = 0; i < ol.z.length; i++) {
            System.out.println(ol.z[i]);
            System.out.println("  ");
        }
        System.out.println(" ");
        for (int x : ol.z) {
            System.out.println(x);
            System.out.println("  ");
        }
    }
}

/*
 Enetr the size of array
5
[I
2
3
4
5
6
2

3

4

5

6


2

3

4

5

6


 */