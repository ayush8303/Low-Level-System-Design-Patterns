package DesignPatterns.BehaviouralPatterns.CommandPattern.Exercise1.GoodCode;

public class Client {
    public static void main(String[] args) {
        TextEditorII textEditor=new TextEditorII();

        //Button
        // Decoupling -> One button can do many types of actions, decoupled from the text editor!
        Button button = new Button();
        button.setCommand(new BoldCommand(textEditor));
        button.setCommand(new ChangeColor(textEditor));
        button.click();
    }
}
