package DesignPatterns.CreationalDP.AbstractFactory.Exp1;

public class Main {

    public static void main(String[] args) {

        GUIFactory fac = new WindowsFactory();
        Button b = fac.createButton();
        CheckBox c = fac.createCheckbox();

        b.render();
        c.render();

    }
}
