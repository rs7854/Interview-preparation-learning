package JavaTopics.Exceptions;

public class TestClassNotFound {
    public static void main(String[] args) throws ClassNotFoundException {
        // Try to load a class by name
        Class.forName("com.example.NonExistentClass"); // This class doesn't exist!
    }
}