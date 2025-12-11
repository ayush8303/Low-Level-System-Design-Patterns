package DesignPatterns.BehaviouralPatterns.ObserverPattern.Exercise2;

public interface Subject {
    public void addObserver(Observer observer);
    public void removeObserver(Observer observer);
    public void notifyObservers();
}
