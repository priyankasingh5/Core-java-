
import java.io.File;

public class DeriveSpace {

    public static void main(String[] args) {
        File file = new File("C:");
        long totalSpace = file.getTotalSpace();
        System.out.println("Total space on " + file + "=" + totalSpace);
        long l = 1024 * 1024 * 1024;
        System.out.println(totalSpace / 1);
        //Check the free space in C:

        long freeSpace = file.getFreeSpace();
        System.out.println("Free space on" + file + "=" + freeSpace + "bytes");
        System.out.println(freeSpace / 1);
    }
}


/*
Total space on C:=326548582400
326548582400
Free space onC:=241094262784bytes
241094262784 */