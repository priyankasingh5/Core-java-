
import java.io.File;

public class DeleteFolder {

    public static void main(String[] args) {
        // File f=new File("D:\JavaPrograms\Input Output Stream\Extrause folder");//escape character samjhega then error dega
        File f = new File("D:\\JavaPrograms\\Input Output Stream\\Extrause folder");
        deleteFolder(f);
        f.delete();
    }

    public static void deleteFolder(File f) {
        File[] files = f.listFiles();
        for (File fi : files) {
            if (fi.isDirectory()) {
                deleteFolder(fi);
            }
            fi.delete();
        }
    }
}
