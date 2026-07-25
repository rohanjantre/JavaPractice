import java.util.TreeMap;
import java.util.TreeSet;

public class TreeSets {
    public static void main(String[] args) {
     TreeSet<Integer> student = new TreeSet<>();
     student.add(23);
     student.add(2);
     student.add(232);
     student.add(23111);
     student.add(23);
     student.add(20000);
     student.add(3);
     student.add(0);

     System.out.println(student);
     System.out.println(student.higher(20));

    }
}
