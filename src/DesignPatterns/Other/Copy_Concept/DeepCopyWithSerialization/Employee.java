package DesignPatterns.Other.Copy_Concept.DeepCopyWithSerialization;

import java.io.Serializable;

public class Employee implements Serializable {

    private String empName;
    private Address address;

    public Employee(String empName, Address address) {
        this.empName = empName;
        this.address = address;
    }

    public void show() {
        System.out.println(empName + " - " + address.getCity());
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}
