package DesignPatterns.BehaviouralPatterns.CommandPattern.Exercise1.BadCode;

public class Client {
    public static void main(String[] args) {
        TextEditor textEditor=new TextEditor();
        BoldButton boldButton=new BoldButton(textEditor);
        ItalicButton italicButton=new ItalicButton(textEditor);
        boldButton.click();
        italicButton.click();  // this button is tightly coupled with TextEditor Class
    }
}
