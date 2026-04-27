package DesignPatterns.Other.Copy_Concept.DeepCopy;

import DesignPatterns.Other.Copy_Concept.Address;

public class EmployeeDeep implements Cloneable{

     private String empName;
     private Address address;

    public  EmployeeDeep (String empName,Address address){
        this.empName = empName;
        this.address = address;
    }



    @Override
    public  EmployeeDeep clone() throws CloneNotSupportedException {
        EmployeeDeep cloned =  (EmployeeDeep) super.clone();
        cloned.address = address.clone(); // Deep copy nested object manually
        return  cloned;
    }

    public void show(){
        System.out.println(empName + " - " + address.getCity());
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }
}
