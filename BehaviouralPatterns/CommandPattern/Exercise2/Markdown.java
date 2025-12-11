package DesignPatterns.BehaviouralPatterns.CommandPattern.Exercise2;

public class Markdown implements FormatStrategy {
    @Override
    public String format(String document){
        return "**" + document + "**";
    }
}
