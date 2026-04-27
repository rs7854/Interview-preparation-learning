package DesignPatterns.CreationalDP.BuilderDP;

public class BuilderDemo {

    public static void main(String[] args) {
        Employee emp = new Employee.Builder("John", "E123")
                .age(30)
                .department("IT")
                .address("Bangalore")
                .build();

        emp.show();
    }

}
