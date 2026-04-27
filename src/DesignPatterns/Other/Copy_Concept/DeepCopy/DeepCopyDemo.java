package DesignPatterns.Other.Copy_Concept.DeepCopy;

import DesignPatterns.Other.Copy_Concept.Address;

public class DeepCopyDemo {

    public static void main(String[] args) throws CloneNotSupportedException {

        Address address1 = new Address("Mumbai");
        EmployeeDeep employee1 = new EmployeeDeep("Ram",address1);

        EmployeeDeep employee2 = employee1.clone();
        employee2.setEmpName("Shyam");
        employee2.getAddress().setCity("Delhi");

        employee1.show();
        employee2.show();


    }



}
