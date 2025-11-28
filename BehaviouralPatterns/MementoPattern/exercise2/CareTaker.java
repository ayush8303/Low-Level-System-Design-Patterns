package DesignPatterns.BehaviouralPatterns.MementoPattern.exercise2;

import java.util.Stack;

public class CareTaker {
    private final Stack<EditorMemento> history;
    CareTaker(){
        history=new Stack<>();
    }
    public void save(GraphicEditor graphicEditor){
        history.push(graphicEditor.save());
    }
    public void undo(GraphicEditor graphicEditor){
        if(!history.empty()) history.pop();
        if(!history.empty()) graphicEditor.restore(history.peek());
    }
}
