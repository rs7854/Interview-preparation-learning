package DesignPatterns.Other.Copy_Concept.DeepCopyWithSerialization;

public class DeepCopyDemoWithSerialization {

    public static void main(String[] args) {

        Address address1 = new Address("Mumbai");
        Employee employee1 = new Employee("Ram",address1);

        // Deep copy using serialization
        Employee emp2 = DeepCopyUtil.deepCopy(employee1);
        emp2.setEmpName("Shayam");
        emp2.getAddress().setCity("Delhi");


        employee1.show();
        emp2.show();
    }
}
