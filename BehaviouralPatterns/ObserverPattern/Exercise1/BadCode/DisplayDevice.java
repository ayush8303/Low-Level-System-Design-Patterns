package DesignPatterns.BehaviouralPatterns.ObserverPattern.Exercise1.BadCode;

public class DisplayDevice {
    private final String deviceName;
    DisplayDevice(String deviceName){
        this.deviceName=deviceName;
    }
    public void showTemp(double temp){
        System.out.println("Temperature showing in Device: " + deviceName + " is " + temp);
    }
}
