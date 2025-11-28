package DesignPatterns.BehaviouralPatterns.MementoPattern.exercise2;

import java.util.List;

public class GraphicEditor{
    private int x,y,size;
    private String color;

    public void write(int x,int y, int size,String color){
        this.x=x;
        this.y=y;
        this.size=size;
        this.color=color;
    }
    public String getDetails(){
        return "Position: "+x+","+y+" Color: "+color+" Size: "+size;
    }
    public EditorMemento save(){
        return new EditorMemento(x,y,size,color);
    }
    public void restore(EditorMemento memento){
        List<Integer> positions=memento.getPosition();
        x= positions.get(0);
        y= positions.get(1);
        size=memento.getSize();
        color=memento.getColor();
    }

}