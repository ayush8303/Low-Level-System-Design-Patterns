package DesignPatterns.BehaviouralPatterns.StrategyPattern.Exercise1.GoodCode;

public class Client {
    public static void main(String[] args) {
        PaymentStrategy debitCard=new DebitCard();
        PaymentStrategy creditCard=new CreditCard();
        PaymentService paymentService=new PaymentService();
        paymentService.setPaymentStrategy(debitCard);
        paymentService.pay();
        paymentService.setPaymentStrategy(creditCard);
        paymentService.pay();
    }
}
