package DesignPatterns.CreationalDP.Prototype.Exp2;

public class Product implements  Cloneable{

    private String name;
    private Double price;
    private String color;
    private String size;

    public Product(String name,Double price,String color,String size){
        this.name = name;
        this.price = price;
        this.color = color;
        this.size = size;
    }

    @Override
    public Product clone()
    {
        try {
            return (Product) super.clone();
        }catch (CloneNotSupportedException e){
            throw new AssertionError();
        }
    }


    // Setters for variations
    public void setColor(String color) {
        this.color = color;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public void showDetails() {
        System.out.println(name + " - " + color + " - " + size + " - ₹" + price);
    }




}
