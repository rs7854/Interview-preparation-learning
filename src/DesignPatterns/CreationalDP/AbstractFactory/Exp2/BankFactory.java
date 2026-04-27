package DesignPatterns.CreationalDP.AbstractFactory.Exp2;

public class BankFactory implements AbstractFactory{

    @Override
    public Loan getLoanName(String lName) {
        return null;
    }

    @Override
    public Bank getBankName(String bName) {
        if(bName.equalsIgnoreCase("HDFC"))
            return new HDFCBank();
        else{
            return new ICICIBank();
        }
    }

}
