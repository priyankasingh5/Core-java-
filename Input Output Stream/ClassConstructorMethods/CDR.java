
import java.io.File;
//create Delete rename

public class CDR {

    public static void main(String[] args) throws Exception {
        File newFile = new File("my_new_file.txt");
        printFileDetails(newFile);

        //create a new file
        boolean fileCreated = newFile.createNewFile();
        if (!fileCreated) {
            System.out.println(newFile + "could not be created .");
        }
        printFileDetails(newFile);

        //delete new file
        newFile.delete();

        System.out.println("After deleting the new file :");
        printFileDetails(newFile);

        //recreate the file
        newFile.createNewFile();
        printFileDetails(newFile);

        //Let's tell the JVM to delete this file on exit
        newFile.deleteOnExit();
        System.out.println("After using deleteOnExit() method : ");
        printFileDetails(newFile);

        //create a new file and rename it
        File firstFile = new File("my_first_file.txt");
        File secondFile = new File("my_second_file.txt");

        fileCreated = firstFile.createNewFile();
        if (fileCreated || firstFile.exists()) {
            printFileDetails(firstFile);
            printFileDetails(secondFile);
        }
    }

    public static void printFileDetails(File f) {
        System.out.println("Absolute Path: " + f.getAbsoluteFile());
        System.out.println("File exists: " + f.exists());
    }
}

/*File exists: false
Absolute Path: d:\JavaPrograms\Input Output Stream\ClassConstructorMethods\my_new_file.txt
File exists: true
After deleting the new file :
Absolute Path: d:\JavaPrograms\Input Output Stream\ClassConstructorMethods\my_new_file.txt
File exists: false
Absolute Path: d:\JavaPrograms\Input Output Stream\ClassConstructorMethods\my_new_file.txt
File exists: true
After using deleteOnExit() method :
Absolute Path: d:\JavaPrograms\Input Output Stream\ClassConstructorMethods\my_new_file.txt
File exists: true
Absolute Path: d:\JavaPrograms\Input Output Stream\ClassConstructorMethods\my_first_file.txt
File exists: true
Absolute Path: d:\JavaPrograms\Input Output Stream\ClassConstructorMethods\my_second_file.txt
File exists: false */