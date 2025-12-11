package DesignPatterns.BehaviouralPatterns.ObserverPattern.Exercise2;

public class Client {
    public static void main(String[] args) {
        InvestorA investorA=new InvestorA("AngleOne");
        InvestorB investorB=new InvestorB("AliBaba");
        StockPriceApplication stockPriceApplication=new StockPriceApplication("tiger",20);
        stockPriceApplication.setStockPrice(100d);
        stockPriceApplication.setStockPrice(60d);

    }
}
