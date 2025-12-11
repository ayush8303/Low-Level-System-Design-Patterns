package DesignPatterns.BehaviouralPatterns.CommandPattern.Exercise1.GoodCode;

public class Button {
    private Command command;
    public void setCommand(Command command){
        this.command = command;
    }
    public void click(){
        command.execute();
    }
}
