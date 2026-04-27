package JavaTopics.Immutability;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Address a1 = new Address("Pune", "MG Road");
        Address a2 = new Address("Mumbai", "Bandra");

        List<Address> list = new ArrayList<>();
        list.add(a1);
        list.add(a2);

        User original = new User("U01", "Ram", LocalDate.of(1990, 1, 1), a1, list);
        User copy = original.deepCopy();

        // Modify original address and list
        a1.setCity("ChangedCity");
        copy.getAddress().setStreet("ChangedStreet");
        list.get(0).setStreet("ChangedStreet");

        System.out.println("Original Address: " + original.getAddress());
        System.out.println("Copied Address:   " + copy.getAddress());

        System.out.println("Original Address List: " + original.getAddressesList());
        System.out.println("Copied Address List:   " + copy.getAddressesList());
    }
}
