package DesignPatterns.BehaviouralPatterns.StrategyPattern.Exercise2;

public class FormatService {
    private FormatStrategy formatStrategy;
    public void setFormatStrategy(FormatStrategy formatStrategy){
        this.formatStrategy=formatStrategy;
    }
    public String format(String document){
        return formatStrategy.format(document);
    }
}
