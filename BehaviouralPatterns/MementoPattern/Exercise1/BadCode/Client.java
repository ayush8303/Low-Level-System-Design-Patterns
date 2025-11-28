package DesignPatterns.BehaviouralPatterns.MementoPattern.Exercise1.BadCode;

public class Client {
    public static void main(String[] args) {
        TextEditor textEditor = new TextEditor();
        textEditor.write("Hello World!");
        textEditor.write("Hello Everyone!"); // can't undo the changes
        System.out.println(textEditor.getContent());
    }
}
