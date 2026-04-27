package DesignPatterns.BehaviouralDP.StrategyDP.Exp1;

public class WalkStrategy implements NavigationStrategy{

    @Override
    public void navigate(String source, String destination) {
        System.out.println("Navigating from " + source + " to " + destination + " by Walking (shortest path).");
    }
}
