package DesignPatterns.CreationalDP.BuilderDP;

public class Employee {

    // Required fields
    private final String name;
    private final String id;

    // Optional fields
    private final int age;
    private final String department;
    private final String address;

    public Employee(Builder builder) {
        this.name = builder.name;
        this.id = builder.id;
        this.age = builder.age;
        this.department = builder.department;
        this.address = builder.address;
    }


    public static class Builder{

        private final String name;
        private final String id;

        private int age;
        private String department;
        private String address;

        public Builder (String name, String id) {
            this.name = name;
            this.id = id;
        }

        public Builder age(int age) {
            this.age = age;
            return this;
        }

        public Builder department(String department) {
            this.department = department;
            return this;
        }

        public Builder address(String address) {
            this.address = address;
            return this;
        }

        public Employee build() {
            return new Employee(this);
        }
    }

    public void show() {
        System.out.println(name + ", " + id + ", " + age + ", " + department + ", " + address);
    }



}
