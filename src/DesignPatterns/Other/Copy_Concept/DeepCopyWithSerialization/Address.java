package DesignPatterns.Other.Copy_Concept.DeepCopyWithSerialization;

import java.io.Serializable;

public class Address implements Serializable {

    private String city;
    Address(String city){
        this.city = city;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
