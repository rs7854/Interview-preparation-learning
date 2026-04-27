package DesignPatterns.CreationalDP.Prototype.Exp1;

public class Cake implements Cloneable{

    private String flavor;
    private String toppings;

    public Cake (String flavor,String toppings){
        this.flavor = flavor;
        this.toppings = toppings;
    }

    //show details
    public void showCake(){
        System.out.println("Cake flavor: " + flavor + ", Toppings: " + toppings);
    }


    // Clone method (Prototype pattern magic happens here)
    public Cake clone (){
        try{
            return  (Cake) super.clone(); // shallow copy (simple object)
        }catch (CloneNotSupportedException exception){
            throw new AssertionError();
        }
    }

    // Setter if we want to change something after cloning
    public void setToppings(String toppings) {
        this.toppings = toppings;
    }
}
