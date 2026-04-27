package DesignPatterns.StructuralDP.Adaptor.Exp1;

public class PrinterAdaptor implements ModernPrinter{

    private final LegacyPrinter legacyPrinter;

    public PrinterAdaptor(LegacyPrinter legacyPrinter){
        this.legacyPrinter = legacyPrinter;
    }

    public void print(String text){
        legacyPrinter.printText(text);
    }

}
