package DesignPatterns.CreationalDP.AbstractFactory.Exp2;

public class LoanFactory implements AbstractFactory {
    @Override
    public Loan getLoanName(String lName) {
        if(lName.equalsIgnoreCase("HomeLoan"))
            return new HomeLoan();
        else return new CarLoan();
    }


    @Override
    public Bank getBankName(String bName) {
        return null;
    }
}
