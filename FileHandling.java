import java.io.File;
import java.io.IOException;

public class FileHandling {
    public static void main(String[] args) throws IOException {
        File file = new File("rohan.txt");

        if (file.createNewFile()) {
            System.out.println("File create successfully");
        } else {
            System.out.println("File alredy exists");
        }

        if (file.delete()) {
            System.out.println("File deleted successfully.");
        } else {
            System.out.println("File could not be deleted.");
        }

    }
}
