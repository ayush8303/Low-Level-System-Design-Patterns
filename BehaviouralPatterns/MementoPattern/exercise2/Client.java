package DesignPatterns.BehaviouralPatterns.MementoPattern.exercise2;

public class Client {
    public static void main(String[] args) {
        CareTaker careTaker = new CareTaker();
        GraphicEditor graphicEditor= new GraphicEditor();
        graphicEditor.write(5,10,100,"black");
        careTaker.save(graphicEditor);
        graphicEditor.write(5,10,500,"red");
        careTaker.save(graphicEditor);
        System.out.println(graphicEditor.getDetails());
        careTaker.undo(graphicEditor);
        System.out.println(graphicEditor.getDetails());
    }
}
