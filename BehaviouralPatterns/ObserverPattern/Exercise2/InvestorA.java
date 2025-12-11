package DesignPatterns.BehaviouralPatterns.ObserverPattern.Exercise2;

public class InvestorA implements Observer{
    final String name;
    InvestorA(String name){
        this.name=name;
    }
    @Override
    public void notify(double price){
        System.out.println("Hye! "+ name+", Current Price is " +  price);
    }
}
