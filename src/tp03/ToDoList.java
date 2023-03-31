package tp03;
import java.time.LocalDate;

/**
* Liste de tâches
*/
public class ToDoList{ // classe
    private TaskInstance[] chores; // attribut
/**
* Liste de tâches
*/

    /**
    * Liste de tâches
    */
    public ToDoList(){ //constructeur
        this.chores = new TaskInstance[5];
    }
    /**
    * Liste de tâches
    */

    public void enlarge(){//méthode
        final TaskInstance[] listeAGRANDIE = new TaskInstance[this.chores.length+5];
        for (int i=0; i<this.chores.length;i+=1){
            listeAGRANDIE[i]=chores[i];
        }
        this.chores=LISTEAGRANDIE;
    }
    /**
    * Liste de tâches
    */

    @Override
    public String toString(){//méthode
        String chaine = "Liste des tâches :\n";
        chaine+="----------------------------";
        for (int i=0;i<this.chores.length;i+=1){
            chaine+=this.chores[i].toString();
            chaine+="\n";
        }
        chaine+="----------------------------";
        return chaine;
    }
    /**
    * Liste de tâches
    */

    public void addTask(TaskInstance aTask){ //méthode
        int temp;
        for (int i=0;i<this.chores.length||this.chores[i]!=null;i+=1){
        }
        temp=i
            if(temp<this.chores.length){
            this.chores[temp]=aTask;
            }
    }
    /**
    * Liste de tâches
    */

    public void removeTask(TaskInstance aTask){//méthode
        int i=0;
        for (;i<this.chores.length||this.chores[i]!=aTask;i+=1);
        if(i<this.chores.length){
            this.chores[i]=null;
        }
    }
    /**
    * Liste de tâches
    */

    public void removeTask(int i){//méthode
        this.chores[i]=null;
    }
    /**
    * Liste de tâches
    */

    public boolean isOverwhelmed(){//méthode
        int i=0;
        for (;i<this.chores.length||this.chores[i]!=null;i+=1);
        if(i<this.chores.length){
            return false;
        }else{
            return true;
        }
    }
    /**
    * Liste de tâches
    */

    public int getNbTask(){//méthode
        int compteur=0;
        for (int i=0; i<this.chores.length; i+=1){
            if(this.chores[i]!=null){
                compteur+=1;
            }
        }
        return compteur;
    }
    /**
    * Liste de tâches
    */

    public void onSickLeave(int nbrDays){//méthode
        for (int i=0; i<this.chores.length; i+=1){
            if(this.chores[i]!=null){
                this.chores[i].delay(nbrDays);
            }
        }
    }

    public TaskInstance[] dueTasks(){//méthode
        TaskInstance[] due = new TaskInstance[this.chores.length];
        for (int i=0; i<this.chores.length; i+=1){
            if(this.chores[i]!=null){
                if(this.chores[i].getDealLine().equals(LocalDate.now())){
                    due[i]=this.chores[i];
                }
            }
        }
        return due;
    }
    /**
    * Liste de tâches
    */

    /*public void emergencySort(){

    }
    public void durationSort(){

    }
    public void senioritySort(){

    }*/
}
