package DesignPatterns.BehaviouralPatterns.CommandPattern.Exercise1.BadCode;

public class BoldButton {
    private final TextEditor textEditor;
    public BoldButton(TextEditor textEditor){
        this.textEditor=textEditor;
    }
    public void click(){
        textEditor.boldText();
    }
}
