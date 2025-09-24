/*Total derives ka space batayega */
import java.io.File;

public class AllDriveSpace {

    public static void main(String[] args) {
        File[] roots = File.listRoots();
        long l = 1024 * 1024 * 1024;
        for (int i = 0; i < roots.length; i++) {
            System.out.println(roots[i]);
            System.out.println("Free space =" + roots[i].getFreeSpace() / 1);
            System.out.println("Usable space =" + roots[i].getUsableSpace() / 1);
            System.out.println("Total space =" + roots[i].getTotalSpace() / 1);
            System.out.println();
        }
    }
}
/*C:\
Free space =241102503936
Usable space =241102503936
Total space =326548582400

D:\
Free space =155933888512
Usable space =155933888512
Total space =162528227328

G:\
Free space =13980438528
Usable space =13980438528
Total space =16106127360 */