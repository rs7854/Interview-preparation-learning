package JavaTopics.ComparatorAndComparable;

import java.util.*;

public class SortMultipleFields {
    public static void main(String[] args) {
        List<Student> list = Arrays.asList(
                new Student(2, "John", 22),
                new Student(1, "Alice", 21),
                new Student(2, "John", 20),
                new Student(1, "Alice", 22),
                new Student(2, "Bob", 23)
        );

//        list.sort(
//                Comparator.comparingInt((Student s) -> s.id)
//                        .thenComparing(s -> s.name)
//                        .thenComparingInt(s -> s.age)
//        );

        Comparator<Student> comparator =  Comparator.comparing(Student::getId)
                                        .thenComparing(Student::getName)
                                        .thenComparing(Student::getAge);

        list.sort(comparator);

        list.forEach(System.out::println);
    }
}