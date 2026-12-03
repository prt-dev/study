
import java.util.ArrayList;

public class ArrayListInJava {

    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Rahul");
        students.add("Amit");
        students.add("Neha");
        students.add("Priya");

        System.out.println("Total students: " + students.size());

        System.out.println("Student list:");

        for (String student : students) {
            System.out.println(student);
        }

        students.remove("Amit");

        System.out.println("After removing Amit:");

        for (String student : students) {
            System.out.println(student);
        }
    }
}