package tp03;
import java.time.LocalDate;
import java.util.Scanner;

public class Task {                                                             
    private String idTask;                                                      
    private LocalDate creationDate;                                             
    private LocalDate deadline;                                                 
    private TaskStatus state;                                                   
    private String description;                                                 
    private int duration;  
    private static int increment = 0;                                                     
                                                                                
    public String getId(){
        return this.idTask;
    }

    public LocalDate getCreationDate(){
        return this.creationDate;
    }

    public LocalDate getDealLine(){
        return this.deadline;
    }

    public TaskStatus getState(){                                               
        return this.state;
    }

    public String getDescription(){
        return this.description;
    }

    public int getDuration(){
        return this.duration;
    }

    public Task(String description, int duration){         
        LocalDate date = LocalDate.now();
        String dateString = date.toString();        
        this.idTask = dateString.substring(2,4)+dateString.substring(5,7)+increment; 
        increment+=1;                                                    
        this.creationDate = date;                                              
        this.deadline = date.plusDays(10);
        this.state = TaskStatus.TODO;
        this.description = description;
        this.duration = duration;
    }

    public Task(String description, LocalDate creation, LocalDate deadline, int duration){
        String dateString = creation.toString();                                                                   
        this.idTask = dateString.substring(2,4)+dateString.substring(5,7)+increment; 
        increment+=1;                                                        
        this.creationDate = creation;                                           
        this.deadline = deadline;                                               
        this.state = TaskStatus.TODO;                                                 
        this.description = description;                                         
        this.duration = duration;                                               
    }

    public String toString(){
        return "("+this.idTask+" = "+this.description+":"+this.state+"("+this.duration+"):"+this.deadline+")";
    }

    public void changeStatus(){
        TaskStatus[] status = TaskStatus.values();
        int ordre = this.state.ordinal();
        if (ordre+1==status.length){
            this.state=status[0];
        } else {
            this.state=status[ordre+1];
        }
    }

    public boolean isLate(){
        return (LocalDate.now().isAfter(this.deadline) && this.state.ordinal()<2);
    }

    public void delay(int nbrDays){
        this.state=this.state.valueOf("DELAYED");
        this.deadline=this.deadline.plusDays(nbrDays);
    }

    public static void main(String[] args){
        Task test0 = new Task("decription de la tâche0",5);
        Task test1 = new Task("decription de la tâche1",4);
        Task test2 = new Task("decription de la tâche2",8);
        LocalDate crea = LocalDate.of(2004,1,15);
        LocalDate desc = LocalDate.of(2022,2,22);
        Task test3 = new Task("tâche3 : creation personnalise",crea,desc,7);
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
