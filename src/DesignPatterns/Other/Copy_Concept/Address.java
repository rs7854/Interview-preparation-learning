package DesignPatterns.Other.Copy_Concept;

public class Address implements Cloneable{

    private String city;
    public Address(String city){
        this.city = city;
    }

    @Override
    public  Address clone() throws CloneNotSupportedException {
        return  (Address) super.clone();
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
