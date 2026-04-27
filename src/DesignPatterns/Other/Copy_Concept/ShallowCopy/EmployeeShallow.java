package DesignPatterns.Other.Copy_Concept.ShallowCopy;

import DesignPatterns.Other.Copy_Concept.Address;

public class EmployeeShallow implements  Cloneable{

    private String empName;
    private Address address;

    public EmployeeShallow(String empName, Address address){
        this.empName = empName;
        this.address = address;
    }

    @Override
    public EmployeeShallow clone() throws CloneNotSupportedException {
        return (EmployeeShallow) super.clone(); // Shallow copy (nested object is shared)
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
