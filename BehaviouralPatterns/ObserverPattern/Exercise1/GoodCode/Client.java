package DesignPatterns.BehaviouralPatterns.ObserverPattern.Exercise1.GoodCode;

public class Client {
    public static void main(String[] args) {
        MobileDevice mobileDevice=new MobileDevice("Oppo");
        Monitor monitor=new Monitor("BenQ");
        WeatherStationIn weatherStationIn=new WeatherStationIn();
        weatherStationIn.attachObserver(monitor);
        weatherStationIn.attachObserver(mobileDevice);
        weatherStationIn.setTemperature(22.9);
        weatherStationIn.detachObserver(monitor);
        weatherStationIn.setTemperature(27.8);
    }
}
