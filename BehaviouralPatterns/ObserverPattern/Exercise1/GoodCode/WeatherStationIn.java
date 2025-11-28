package DesignPatterns.BehaviouralPatterns.ObserverPattern.Exercise1.GoodCode;

import java.util.*;

public class WeatherStationIn implements Subject{
    final List<Observer> observerList;
    private double temperature;
    public WeatherStationIn(){
        observerList = new ArrayList<>(); //Empty
    }
    public void setTemperature(double temperature){
        this.temperature=temperature;
        notifyObservers();
    }
    @Override
    public void attachObserver(Observer observer){
        observerList.add(observer);
    }
    @Override
    public void detachObserver(Observer observer){
        observerList.remove(observer);
    }
    @Override
    public void notifyObservers(){
        for(Observer observer:observerList){
            observer.notify(temperature);
        }
    }
}
