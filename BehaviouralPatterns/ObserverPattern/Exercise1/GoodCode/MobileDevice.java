package DesignPatterns.BehaviouralPatterns.ObserverPattern.Exercise1.GoodCode;

public class MobileDevice implements Observer{

    private final String name;
    MobileDevice(String name){
        this.name=name;
    }
    @Override
    public void notify(double temperature){
        System.out.println("Temperature on "+name+" Mobile is: "+temperature);
    }
}
