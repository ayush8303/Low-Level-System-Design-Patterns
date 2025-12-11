package DesignPatterns.BehaviouralPatterns.StrategyPattern.Exercise1.GoodCode;

public class DebitCard implements PaymentStrategy{
    @Override
    public void processPayment(){
        System.out.println("Processing payment via Debit Card");
    }
}
