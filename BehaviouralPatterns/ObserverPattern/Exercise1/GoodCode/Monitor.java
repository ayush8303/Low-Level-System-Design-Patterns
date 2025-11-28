package DesignPatterns.BehaviouralPatterns.ObserverPattern.Exercise1.GoodCode;

public class Monitor implements Observer{
    final String name;
    Monitor(String name){
        this.name=name;
    }
    @Override
    public void notify(double temperature){
        System.out.println("Temperature on "+name+" Monitor is: "+temperature);
    }
}
