package DesignPatterns.BehaviouralPatterns.MementoPattern.Exercise1.GoodCode;

public class Client {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        CareTaker careTaker = new CareTaker();
        editor.write("Hello World");
        careTaker.saveState(editor);
        editor.write("Hello Everyone!");
        careTaker.saveState(editor);
        System.out.println(editor.getContent());
        careTaker.undo(editor);
        System.out.println(editor.getContent());
    }
}
