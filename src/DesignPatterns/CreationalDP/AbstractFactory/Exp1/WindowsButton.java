package DesignPatterns.CreationalDP.AbstractFactory.Exp1;

public class WindowsButton implements Button{
    @Override
    public void render() {
        System.out.println("Rendering Windows Button");
    }
}
