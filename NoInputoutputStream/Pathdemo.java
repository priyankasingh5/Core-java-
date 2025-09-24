
import java.nio.file.Path;
import java.nio.file.Paths;

public class Pathdemo {

    public static void main(String[] args) {
        Path p1 = Paths.get("e:\\manish123\\demo\\Hathi.java");
        printDetails(p1);
        Path p2 = Paths.get("Pathdemo.java");
        printDetails(p2);
    }

    public static void printDetails(Path p) {
        System.out.println("Details for path: " + p);
        int count = p.getNameCount();
        System.out.println("Name count: " + count);
        for (int i = 0; i < count; i++) {
            Path name = p.getName(i);
            System.out.println("Name at index " + i + " is " + name);
        }
        Path parent = p.getParent();
        Path root = p.getRoot();
        Path fileName = p.getFileName();
        System.out.println("Parent: " + parent + ", Root:" + root + ", File Name: " + fileName);
        System.out.println("Absolute Path: " + p.isAbsolute());

    }
}
/*Name count: 3
Name at index 0 is manish123
Name at index 1 is demo
Name at index 2 is Hathi.java
Parent: e:\manish123\demo, Root:e:\, File Name: Hathi.java
Absolute Path: true
Details for path: Pathdemo.java
Name count: 1
Name at index 0 is Pathdemo.java
Parent: null, Root:null, File Name: Pathdemo.java    
Absolute Path: false */