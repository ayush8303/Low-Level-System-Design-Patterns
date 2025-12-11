package DesignPatterns.BehaviouralPatterns.StrategyPattern.Exercise1.BadCode;

public class Client {
    public static void main(String[] args) {
        PaymentService paymentService=new PaymentService();
        paymentService.processPayment("Credit Card");
        paymentService.processPayment("Pay Pal");
        paymentService.processPayment("UPI");
    }
}
