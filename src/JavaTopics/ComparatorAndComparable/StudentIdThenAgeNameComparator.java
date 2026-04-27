package JavaTopics.ComparatorAndComparable;

import java.util.Comparator;

public class StudentIdThenAgeNameComparator implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        // 1. Compare by ID
        int idCompare = Integer.compare(s1.getId(), s2.getId());
        if (idCompare != 0) return idCompare;

        // 2. Compare by Name
        int nameCompare = s1.getName().compareTo(s2.getName());
        if (nameCompare != 0) return nameCompare;

        // 3. Compare by Age
        return Integer.compare(s1.getAge(), s2.getAge());
    }
}
