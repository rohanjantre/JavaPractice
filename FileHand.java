import java.io.File;
import java.io.FileWriter;
import java.io.Writer;

public class FileHand {
    public static void main(String[] args) throws Exception {
        File file = new File("ram.txt");

        if (file.createNewFile()) {
            System.out.println("File create successfully");
        } else {
            System.out.println("alredy exists");
        }
        System.out.println(file.canRead());
        System.out.println(file.canWrite());

        Writer wr = new FileWriter("ram.txt");
        wr.write("hi my name is rohan not ram");
        wr.close();
        System.out.println("data written successfully");
       
    }
}
