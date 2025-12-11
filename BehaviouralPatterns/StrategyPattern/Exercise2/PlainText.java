package DesignPatterns.BehaviouralPatterns.StrategyPattern.Exercise2;

public class PlainText implements FormatStrategy{
    @Override
    public String format(String document) {
        return document;
    }
}
