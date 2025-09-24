
import java.io.File;

public class EmptyDir {

    public static void main(String[] args) {
        File file = new File("D:\\JavaPrograms\\Input Output Stream\\Extrause");

        if (file.isDirectory()) {
            String[] files = file.list();
            if (files.length > 0) {
                System.out.println("The" + file.getPath() + "  is not empty ");
            }
        }
    }
}

/*TheD:\JavaPrograms\Input Output Stream\Extrause  is not empty  */