package DesignPatterns.BehaviouralDP.StrategyDP.Exp1;

public class Main {

    public static void main(String[] args) {

        Navigator navigator = new Navigator();
        navigator.setNavigationStrategy(new CarStrategy());
        navigator.startNavigation("Home", "Office");

        navigator.setNavigationStrategy(new BikeStrategy());
        navigator.startNavigation("Home", "Gym");

        navigator.setNavigationStrategy(new WalkStrategy());
        navigator.startNavigation("Park", "Library");

    }
}
