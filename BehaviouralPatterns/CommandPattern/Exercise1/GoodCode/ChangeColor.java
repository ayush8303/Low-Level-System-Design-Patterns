package DesignPatterns.BehaviouralPatterns.CommandPattern.Exercise1.GoodCode;

public class ChangeColor implements Command{
    private final TextEditorII textEditor;
    public ChangeColor(TextEditorII textEditor){
        this.textEditor=textEditor;
    }
    @Override
    public void execute(){
        textEditor.changeColor();
    }
}
