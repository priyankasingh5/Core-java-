
import java.io.IOException;
import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import static java.nio.file.StandardCopyOption.COPY_ATTRIBUTES;
import static java.nio.file.StandardCopyOption.REPLACE_EXISTING;

public class CopyFile {

    public static void main(String[] args) {
        Path source = Paths.get("D:\\JavaPrograms\\NoInputoutputStream\\hey.txt");
        Path target = Paths.get("D:\\JavaPrograms\\NoInputoutputStream\\hello.txt");
        try {
            Path p = Files.copy(source, target, REPLACE_EXISTING, COPY_ATTRIBUTES);
            System.out.println(source + " has been copied to " + p);
        } catch (FileAlreadyExistsException e) {
            System.out.println(target + " already exists.");
        } catch (DirectoryNotEmptyException e) {
            System.out.println(target + "is not empty.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

/*java.nio.file.NoSuchFileException: D:\JavaPrograms\NoInputoutputStream\hey.txt
        at java.base/sun.nio.fs.WindowsException.translateToIOException(WindowsException.java:85)
        at java.base/sun.nio.fs.WindowsException.rethrowAsIOException(WindowsException.java:103)
        at java.base/sun.nio.fs.WindowsException.rethrowAsIOException(WindowsException.java:108)
        at java.base/sun.nio.fs.WindowsFileCopy.copy(WindowsFileCopy.java:99)
        at java.base/sun.nio.fs.WindowsFileSystemProvider.copy(WindowsFileSystemProvider.java:278)
        at java.base/java.nio.file.Files.copy(Files.java:1189)
        at CopyFile.main(CopyFile.java:17) */