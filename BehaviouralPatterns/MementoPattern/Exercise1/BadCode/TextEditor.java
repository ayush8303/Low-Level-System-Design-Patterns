package DesignPatterns.BehaviouralPatterns.MementoPattern.Exercise1.BadCode;

public class TextEditor {
    private String content;
    public void write(String text){
        this.content=text;
    }
    public String getContent(){
        return content;
    }
}
