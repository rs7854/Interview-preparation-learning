package JavaTopics.ComparatorAndComparable;

import java.util.*;

public class ComparatorExample {

    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student(2, "John", 22));
        list.add(new Student(1, "Alice", 21));
        list.add(new Student(2, "John", 20));
        list.add(new Student(1, "Alice", 22));
        list.add(new Student(2, "Bob", 23));


        list.sort(new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                int result = Integer.compare(o1.id, o2.id);
                if (result != 0) return result;

                result = o1.name.compareTo(o2.name);
                if (result != 0) return result;

                // 3. Compare by age
                return Integer.compare(o1.age, o2.age);

            }


        });

        for (Student s : list) {
            System.out.println(s);
        }
    }
}
