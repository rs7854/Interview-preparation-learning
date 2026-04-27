package DesignPatterns.BehaviouralDP.StrategyDP.Exp1;

public class Navigator {

    private NavigationStrategy navigationStrategy;

    public void setNavigationStrategy(NavigationStrategy navigationStrategy) {
        this.navigationStrategy = navigationStrategy;
    }

    public void startNavigation(String source,String destination){
        if(navigationStrategy==null){
            throw new IllegalStateException("Navigation strategy not set");
        }
        navigationStrategy.navigate(source, destination);
    }
}
