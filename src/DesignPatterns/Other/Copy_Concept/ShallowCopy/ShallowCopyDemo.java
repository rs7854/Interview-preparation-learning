package DesignPatterns.Other.Copy_Concept.ShallowCopy;

import DesignPatterns.Other.Copy_Concept.Address;

public class ShallowCopyDemo {

    public static void main(String[] args) throws CloneNotSupportedException {

        Address address1 = new Address("MUMBAI");
        EmployeeShallow employeeShallow1 = new EmployeeShallow("Ram",address1);


        EmployeeShallow employeeShallow2 = employeeShallow1.clone(); //shallow copy
        employeeShallow2.setEmpName("Shyam");
        employeeShallow2.getAddress().setCity("Delhi");


        employeeShallow1.show();
        employeeShallow2.show();

    }


}
