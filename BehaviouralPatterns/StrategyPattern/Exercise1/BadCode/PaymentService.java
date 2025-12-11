package DesignPatterns.BehaviouralPatterns.StrategyPattern.Exercise1.BadCode;

public class PaymentService {
    public void processPayment(String paymentMethod){
        if(paymentMethod.equals("Credit Card")){
            System.out.println("Processing Payment via Credit Card");
        }
        else if(paymentMethod.equals("Pay Pal")){
            System.out.println("Processing Payment via Pay Pal");
        }
        else {
            throw new IllegalArgumentException("Payment Unsupported");
        }
    }
}
