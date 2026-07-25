import java.util.ArrayList;
import java.util.Scanner;

public class ArrayLists {
    public static void main(String[] args) {
        ArrayList<Object> fruit = new ArrayList<>();
        int givennumber = 4;

        for (int i = 1; i <= givennumber; i++) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter your string: ");
            String a = sc.next();

            fruit.add(a);
        }

        System.out.println(fruit);

        for (int i = 0; i <= fruit.size() - 1; i++) {
            System.out.println(fruit.get(i));
        }
    }
}