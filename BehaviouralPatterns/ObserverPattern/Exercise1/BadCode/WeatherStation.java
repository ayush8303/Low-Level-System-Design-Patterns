package DesignPatterns.BehaviouralPatterns.ObserverPattern.Exercise1.BadCode;

public class WeatherStation {
    private double temperature;
    private final DisplayDevice displayDevice;
    WeatherStation(DisplayDevice displayDevice){
        this.displayDevice=displayDevice;
    }
    public void setTemperature(double temperature){
        this.temperature=temperature;
        notifyDevice();
    }
    public void notifyDevice(){
        displayDevice.showTemp(temperature);
    }
}
