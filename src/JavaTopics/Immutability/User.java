package JavaTopics.Immutability;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class User {
    private final String userId;
    private final String username;
    private final LocalDate dob;
    private final Address address;
    private final List<Address> addressesList;

    public User(String userId, String username, LocalDate dob, Address address, List<Address> addressesList) {
        this.userId = userId;
        this.username = username;
        this.dob = dob;
        this.address = new Address(address); // ✅ deep copy

        // ✅ Deep copy each address in the list
        List<Address> copiedList = new ArrayList<>();
        for (Address addr : addressesList) {
            copiedList.add(new Address(addr));
        }
        this.addressesList = Collections.unmodifiableList(copiedList); // make list immutable
    }

    public String getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public LocalDate getDob() {
        return dob;
    }

    public Address getAddress() {
        return new Address(address); // ✅ defensive copy
    }

    public List<Address> getAddressesList() {
        // ✅ return a deep copy of the list to preserve immutability
        List<Address> copied = new ArrayList<>();
        for (Address addr : addressesList) {
            copied.add(new Address(addr));
        }
        return Collections.unmodifiableList(copied);
    }

    public User deepCopy() {
        // ✅ safe because constructor already deep copies everything
        return new User(userId, username, dob, new Address(address), getAddressesList());
    }
}
