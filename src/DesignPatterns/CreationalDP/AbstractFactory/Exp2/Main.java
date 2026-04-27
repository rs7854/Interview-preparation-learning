package DesignPatterns.CreationalDP.AbstractFactory.Exp2;

public class Main {

    public static void main(String[] args) {
        AbstractFactory b = AbstractFactory.getFactory("Bank");
        b.getBankName("HDFC");
        b.getLoanName("Home");
    }
}
