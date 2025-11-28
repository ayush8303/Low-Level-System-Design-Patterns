package DesignPatterns.BehaviouralPatterns.MementoPattern.Exercise1.GoodCode;

import java.util.Stack;

public class CareTaker {
    private final Stack<EditorMemento> history;
    CareTaker(){
        history=new Stack<>();
    }
    public void saveState(TextEditor editor){
        history.push(editor.save());
    }
    public void undo(TextEditor editor){
        if(!history.empty()){
            history.pop();
            editor.restore(history.peek());
        }
    }
}
