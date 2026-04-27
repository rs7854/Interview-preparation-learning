package JavaTopics.Other;

import java.io.*;

public class SerializeDeserializeDemo {

    // Serialize any Serializable object to given filename
    public static void serialize(Object obj, String filename) {
        try (FileOutputStream fos = new FileOutputStream(filename);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(obj);
            System.out.println("Object serialized to " + filename);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Deserialize object from given filename and cast to User
    public static User deserialize(String filename) {
        try (FileInputStream fis = new FileInputStream(filename);
             ObjectInputStream ois = new ObjectInputStream(fis)) {

            return (User) ois.readObject();

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void main(String[] args) {
        User user = new User("Alice", 30);

        // Serialize User object
        serialize(user, "user.ser");

        // Deserialize User object
        User deserializedUser = deserialize("user.ser");

        System.out.println("Deserialized User: " + deserializedUser);
    }
}
