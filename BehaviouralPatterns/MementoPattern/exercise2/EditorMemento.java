package DesignPatterns.BehaviouralPatterns.MementoPattern.exercise2;

import java.util.ArrayList;
import java.util.List;

public class EditorMemento {
    private final int x,y,size;
    private final String color;

    EditorMemento(int x,int y,int size,String color){
        this.x=x;
        this.y=y;
        this.size=size;
        this.color=color;
    }
    public List<Integer> getPosition(){
        List<Integer> positions=new ArrayList<>();
        positions.add(x);
        positions.add(y);
        return positions;
    }
    public int getSize(){
        return size;
    }
    public String getColor(){
        return color;
    }
}
