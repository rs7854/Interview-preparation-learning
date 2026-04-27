package JavaTopics.ComparatorAndComparable;

public class Student_Comparable implements Comparable<Student_Comparable>{

    int id;
    String name;

    public Student_Comparable(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public int compareTo(Student_Comparable other) {
        return this.id - other.id;
    }

    @Override
    public String toString() {
        return id + " - " + name;
    }
}
