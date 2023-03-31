package tp03;
import java.time.LocalDate;
//import java.util.Scanner;

/**
* Task instance
*/
public class TaskInstance {                                                             
    private String idTask;// attribut
    private LocalDate creationDate;// attribut
    private LocalDate deadline;// attribut 
    private TaskStatus state;// attribut
    private String description;// attribut
    private int duration;// attribut
    private static int increment = 0; /// attribut
/**
* Crée des tâches
*/

    /**
    * Crée des tâches
    */ 
    public String canIGetTheId(){
        return this.idTask;
    }
    /**
    * Crée des tâches
    */ 

    public LocalDate getCreationDate(){
        return this.creationDate;
    }
    /**
    * Crée des tâches
    */ 

    public LocalDate getDealLine(){//méthode
        return this.deadline;
    }
    /**
    * Crée des tâches
    */ 

    public TaskStatus getState(){//méthode
        return this.state;
    }
    /**
    * Crée des tâches
    */ 

    public String getDescription(){//méthode
        return this.description;
    }
    /**
    * Crée des tâches
    */ 

    public int getDuration(){ //méthode
        return this.duration;
    }
    /**
    * Crée des tâches
    */ 

    public TaskInstance(String description, int duration){         
        LocalDate final TODAY = LocalDate.now();
        String dateString = TODAY.toString();        
        this.idTask = dateString.substring(2,4)+dateString.substring(5,7)+increment; 
        increment+=1;                                                    
        this.creationDate = TODAY;                                              
        this.deadline = TODAY.plusDays(10);
        this.state = TaskStatus.TODO;
        this.description = description;
        this.duration = duration;
    }
    /**
    * Crée des tâches
    */ 

    public TaskInstance(String description, LocalDate creation, LocalDate deadline, int duration){
        String dateString = creation.toString();                                                                   
        this.idTask = dateString.substring(2,4)+dateString.substring(5,7)+increment; 
        increment+=1;                                                        
        this.creationDate = creation;                                           
        this.deadline = deadline;                                               
        this.state = TaskStatus.TODO;                                                 
        this.description = description;                                         
        this.duration = duration;                                               
    }
    /**
    * Crée des tâches
    */ 

    public String toString(){
        return "("+this.idTask+" = "+this.description+":"+this.state+"("+this.duration+"):"+this.deadline+")";
    }
    /**
    * Crée des tâches
    */ 

    public void changeStatus(){
        TaskStatus[] status = TaskStatus.values();
        int ordre = this.state.ordinal();
        if (ordre+1==status.length){
            this.state=status[0];
        } else {
            this.state=status[ordre+1];
        }
    }
    /**
    * Crée des tâches
    */ 

    public boolean isLate(){
        return (LocalDate.now().isAfter(this.deadline) && this.state.ordinal()<2);
    }
    /**
    * Crée des tâches
    */ 

    public void delay(int nbrDays){
        this.state=this.state.valueOf("DELAYED");
        this.deadline=this.deadline.plusDays(nbrDays);
    }
    /**
    * Crée des tâches
    */ 

    public static void main(String[] args){
        TaskInstance test0 = new TaskInstance("decription de la tâche0",5);
        TaskInstance test1 = new TaskInstance("decription de la tâche1",4);
        TaskInstance test2 = new TaskInstance("decription de la tâche2",8);
        LocalDate crea = LocalDate.of(2004,1,15);
        LocalDate desc = LocalDate.of(2022,2,22);
        TaskInstance test3 = new TaskInstance("tâche3 : creation personnalise",crea,desc,7);
        test1.changeStatus();
        test0.delay(10);
        System.out.println(test0.toString());
        System.out.println(test1.toString());
        System.out.println(test2.toString());
        System.out.println(test3.toString());
        System.out.println(test0.isLate());
        System.out.println(test3.isLate());
    }

}
