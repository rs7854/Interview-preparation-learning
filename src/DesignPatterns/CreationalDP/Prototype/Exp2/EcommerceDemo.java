package DesignPatterns.CreationalDP.Prototype.Exp2;

public class EcommerceDemo {


    /*
        “In enterprise applications like e-commerce,
         Prototype pattern is useful when we have base objects (like a T-shirt)
         and need many similar variations (color/size). Instead of creating new objects from scratch,
         we clone a base product and just modify small attributes.
         This improves performance and reduces complexity when handling large catalogs.”
     */
    

    public static void main(String[] args) {

        // Base Prototype Product
        Product baseTShirt = new Product("Polo T-Shirt", 799.0, "White", "M");


        Product redSmall = baseTShirt.clone();
        redSmall.setColor("Red");
        redSmall.setSize("S");

        Product blackLarge = baseTShirt.clone();
        blackLarge.setColor("Black");
        blackLarge.setSize("L");

        Product blueMedium = baseTShirt.clone();
        blueMedium.setColor("Blue");
        blueMedium.setSize("M");

        // Show all products
        baseTShirt.showDetails();  // Polo T-Shirt - White - M - ₹799.0
        redSmall.showDetails();    // Polo T-Shirt - Red - S - ₹799.0
        blackLarge.showDetails();  // Polo T-Shirt - Black - L - ₹799.0
        blueMedium.showDetails();  // Polo T-Shirt - Blue - M - ₹799.0
    }
}
