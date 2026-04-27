package DesignPatterns.CreationalDP.AbstractFactory.Exp1;

public class WindowsCheckBox implements CheckBox{
    @Override
    public void render() {
        System.out.println("Rendering Windows CheckBox");
    }
}
