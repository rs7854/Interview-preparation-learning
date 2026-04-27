package DesignPatterns.StructuralDP.Adaptor.Exp1;

public class AdaptorDemo {

    public static void main(String[] args) {

        LegacyPrinter oldPrinter = new LegacyPrinter();
        ModernPrinter modernPrinter = new PrinterAdaptor(oldPrinter);
        modernPrinter.print("Hello Adaptor!");
    }
}
