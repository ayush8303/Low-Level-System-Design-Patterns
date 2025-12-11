package DesignPatterns.BehaviouralPatterns.ObserverPattern.Exercise2;

import java.util.*;

public class StockPriceApplication implements Subject{
    final List<Observer> observerList;
    private double stockPrice;
    final String symbol;
    final int threshold;
    StockPriceApplication(String symbol, int threshold){
        this.symbol=symbol;
        this.threshold=threshold;
        observerList=new ArrayList<>();
    }
    public void setStockPrice(Double stockPrice){
        double difference=Math.abs(this.stockPrice-stockPrice);
        double changePercentage=this.stockPrice>0.0d?((difference/this.stockPrice)*100d):100d;
        System.out.println("change of "+changePercentage);
        this.stockPrice=stockPrice;
        if(changePercentage>=threshold){
            notifyObservers();
        }
    }
    @Override
    public void addObserver(Observer observer){
        observerList.add(observer);
    }
    @Override
    public void removeObserver(Observer observer){
        observerList.remove(observer);
    }
    @Override
    public void notifyObservers(){
        for(Observer observer:observerList){
            observer.notify(stockPrice);
        }
    }
}
