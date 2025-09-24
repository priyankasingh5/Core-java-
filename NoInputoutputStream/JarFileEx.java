
import java.util.jar.*;
import java.util.jar.JarFile;

public class JarFileEx {

    public static void main(String args[]) throws IOException {
        JarFile jarFile = new JarFile("D:\\JavaPrograms\\NoInputoutputStream\\tl.jar");
        Enumeration e = jarFile.entries();
        while (e.hasMoreElements()) {
            process(e.nextElement());
        }
        jarFile.close();

    }

    private static void process(Object obj) {
        JarEntry entry = (JarEntry) obj;
        String name = entry.getName();
        long size = entry.getSize();
        long compressedSize = entry.getCompressedSize();
        System.out.println(name + "\t" + size + "\t" + compressedSize);
    }
}
