package DesignPatterns.BehaviouralPatterns.CommandPattern.Exercise1.BadCode;

public class ItalicButton {
    private final TextEditor textEditor;
    public ItalicButton(TextEditor textEditor){
        this.textEditor=textEditor;
    }
    public void click(){
        textEditor.italicizeText();
    }
}
