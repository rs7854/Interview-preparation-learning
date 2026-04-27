package JavaTopics.ComparatorAndComparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparableExample {

    public static void main(String[] args) {
        List<Student_Comparable> students = new ArrayList<>();
        students.add(new Student_Comparable(3, "John"));
        students.add(new Student_Comparable(1, "Alice"));
        students.add(new Student_Comparable(2, "Bob"));

        Collections.sort(students);

        System.out.println("Sorted by ID:");
        for (Student_Comparable s : students) {
            System.out.println(s);
        }
    }
}
