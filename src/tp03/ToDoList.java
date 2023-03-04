package tp03;
import java.time.LocalDate;

public class ToDoList{
    private Task[] chores;

    public ToDoList(){
        this.chores = new Task[5];
    }

    public void enlarge(){
        Task[] temp = new Task[this.chores.length+5];
        for (int i=0; i<this.chores.length;i+=1){
            temp[i]=chores[i];
        }
        this.chores=temp;
    }

    public String toString(){
        String chaine = "Liste des tâches :\n";
        chaine+="----------------------------";
        for (int i=0;i<this.chores.length;i+=1){
            chaine+=this.chores[i].toString();
            chaine+="\n";
        }
        chaine+="----------------------------";
        return chaine;
    }

    public void addTask(Task aTask){
        int i=0;
        for (;i<this.chores.length||this.chores[i]!=null;i+=1);
        if(i<this.chores.length){
            this.chores[i]=aTask;
        }
    }

    public void removeTask(Task aTask){
        int i=0;
        for (;i<this.chores.length||this.chores[i]!=aTask;i+=1);
        if(i<this.chores.length){
            this.chores[i]=null;
        }
    }

    public void removeTask(int i){
        this.chores[i]=null;
    }

    public boolean isOverwhelmed(){
        int i=0;
        for (;i<this.chores.length||this.chores[i]!=null;i+=1);
        if(i<this.chores.length){
            return false;
        }else{
            return true;
        }
    }

    public int getNbTask(){
        int compteur=0;
        for (int i=0; i<this.chores.length; i+=1){
            if(this.chores[i]!=null){
                compteur+=1;
            }
        }
        return compteur;
    }

    public void onSickLeave(int nbrDays){
        for (int i=0; i<this.chores.length; i+=1){
            if(this.chores[i]!=null){
                this.chores[i].delay(nbrDays);
            }
        }
    }

    public Task[] dueTasks(){
        Task[] due = new Task[this.chores.length];
        for (int i=0; i<this.chores.length; i+=1){
            if(this.chores[i]!=null){
                if(this.chores[i].getDealLine().equals(LocalDate.now())){
                    due[i]=this.chores[i];
                }
            }
        }
        return due;
    }

    public void emergencySort(){

    }
    public void durationSort(){

    }
    public void senioritySort(){

    }
}
