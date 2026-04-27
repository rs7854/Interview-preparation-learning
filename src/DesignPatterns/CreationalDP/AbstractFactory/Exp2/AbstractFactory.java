package DesignPatterns.CreationalDP.AbstractFactory.Exp2;

public interface AbstractFactory {

    public Loan getLoanName(String lName) ;
    public Bank getBankName(String bName);

    public static AbstractFactory getFactory(String choice){
        if(choice.equalsIgnoreCase("Bank")){
            return new BankFactory();
        } else if(choice.equalsIgnoreCase("Loan")){
            return new LoanFactory();
        }
        return null;
    }
}
