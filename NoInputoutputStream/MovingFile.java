
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import static java.nio.file.StandardCopyOption.ATOMIC_MOVE;

public class MovingFile {

    public static void main(String[] args) throws Exception {
        Path source = Paths.get("D:\\JavaPrograms\\NoInputoutputStream\\hey.txt");
        Path target = Paths.get("D:\\JavaPrograms\\NoInputoutputStream\\hello.txt");
        try {
            Path p = Files.move(source, target, ATOMIC_MOVE);
            System.out.println(source + " has been moved to " + p);
        } catch (NoSuchFileException e) {
            System.out.println("Source/target does not exist.");
        } catch (FileAlreadyExistsException e) {
            System.out.println(target + " already exists. Move failed.");
        } catch (DirectoryNotEmptyException e) {
            System.out.println(target + " is not empty. Move failed.");
        } catch (AtomicMoveNotSupportedException e) {
            System.out.println("Atomic move is not supported. Move failed.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
/*Source/target does not exist. */