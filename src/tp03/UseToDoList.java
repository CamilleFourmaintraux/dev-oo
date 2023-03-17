package tp03;
import java.time.LocalDate;

public class UseToDoList{

    

    public static void main(String[] args){
        ToDoList Alice = new ToDoList();
        ToDoList Bruno = new ToDoList();
        Alice.addTask(new Task("a1",3));
        Alice.addTask(new Task("a2",4));
        Alice.addTask(new Task("a3",5));
        Bruno.addTask(new Task("b1",1));
        Bruno.addTask(new Task("b2",5));
        Bruno.addTask(new Task("b3",9));
        System.out.println(Alice.isOverwhelmed());
        System.out.println(Alice.toString());
        System.out.println(Bruno.toString());
        // TODO Fix this
        //Alice.sickDays(Bruno);
        System.out.println(Alice.toString());
        System.out.println(Bruno.toString());
    }




}
