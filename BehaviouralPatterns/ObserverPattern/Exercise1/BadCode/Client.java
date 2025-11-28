package DesignPatterns.BehaviouralPatterns.ObserverPattern.Exercise1.BadCode;

public class Client {
    public static void main(String[] args) {
        DisplayDevice displayDevice = new DisplayDevice("Mobile");
        WeatherStation weatherStation=new WeatherStation(displayDevice);
        weatherStation.setTemperature(20.4);
        weatherStation.setTemperature(18.9);

    }
}
