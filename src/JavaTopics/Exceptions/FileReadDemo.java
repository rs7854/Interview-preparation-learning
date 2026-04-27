//package JavaTopics.Exceptions;
//
//import java.io.FileReader;
//import java.io.IOException;
//
//public class FileReadDemo {
//
//    public void readFile()  {
//        FileReader reader = new FileReader("data.txt");  // this line might fail
//        System.out.println("File read successfully.");
//    }
//
//    public void validateName(String name) throws MyCheckedException {
//        if (name == null || name.isEmpty()) {
//            throw new MyCheckedException("Name can't be empty");
//        } else {
//            System.out.println("Name is valid: " + name);
//        }
//    }
//
//
//    public static void main(String[] args) {
//
//        FileReadDemo demo = new FileReadDemo();
//        demo.readFile(); // ✅ must handle or declare IOException
//
//
//    }
//}
