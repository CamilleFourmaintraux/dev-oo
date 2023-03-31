package tp03;
//import java.time.LocalDate;

/**
* Test de la liste de tâche
*/
public class UseToDoList{//classe
/**
* Test de la Liste de tâches
*/
    
    /**
    * Boucle principale de test de Liste de tâches
    */
    public static void mainBoucle(String[] args){//boucle principale
        final ToDoList alice = new ToDoList();
        final ToDoList bruno = new ToDoList();
        Alice.addTask(new Task("a1",3));
        Alice.addTask(new Task("a2",4));
        Alice.addTask(new Task("a3",5));
        Bruno.addTask(new Task("b1",1));
        Bruno.addTask(new Task("b2",5));
        Bruno.addTask(new Task("b3",9));
        System.out.println(alice.isOverwhelmed());
        System.out.println(alice.toString());
        System.out.println(bruno.toString());
        // TODO Fix this
        //Alice.sickDays(Bruno);
        System.out.println(alice.toString());
        System.out.println(bruno.toString());
    }




}
