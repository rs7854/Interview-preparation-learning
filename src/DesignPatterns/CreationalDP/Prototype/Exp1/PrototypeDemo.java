package DesignPatterns.CreationalDP.Prototype.Exp1;

public class PrototypeDemo {

    public static void main(String[] args) {

        // Step 1: Create an original prototype object (Chocolate Cake)
        Cake chocolateCake = new Cake("Chocolate","Choco chips");

        // Step 2: Clone it to create a new cake (copy of chocolate cake)
        Cake birthdayCake = chocolateCake.clone();

        // Step 3: Change toppings of cloned cake
        birthdayCake.setToppings("Choco Chips + Sprinkles");

        // Step 4: Show details of both cakes
        System.out.println("Original Cake:");
        chocolateCake.showCake();

        System.out.println("Cloned Cake (Birthday Special):");
        birthdayCake.showCake();




    }
}
