package DesignPatterns.BehaviouralPatterns.CommandPattern.Exercise1.GoodCode;

// Concrete Classes for Commands
public class BoldCommand implements Command{
    private final TextEditorII textEditor;
    public BoldCommand (TextEditorII textEditor){
        this.textEditor=textEditor;
    }
    @Override
    public void execute(){
        textEditor.boldText();
    }
}
