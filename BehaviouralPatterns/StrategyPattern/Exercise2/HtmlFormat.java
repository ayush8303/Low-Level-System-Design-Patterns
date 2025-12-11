package DesignPatterns.BehaviouralPatterns.StrategyPattern.Exercise2;

public class HtmlFormat implements FormatStrategy{
    @Override
    public String format(String document){
        return "<html><body>" + document+ "</body></html>";
    }
}
