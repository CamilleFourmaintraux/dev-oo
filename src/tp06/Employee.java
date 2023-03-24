package tp06;
import java.time.LocalDate;

//classe abstraite pour créer des employés
public abstract class Employee{
    private String name; //classe abstraite pour créer des employés
    private LocalDate hiringDate;
    
    //Crée une nouvelle instance d'employé
    public Employee(String name, LocalDate hiringDate){
        this.name=name;
        this.hiringDate=hiringDate;
    }

    //renvoie le nom de l'instance
    public String getName(){
        return this.name;
    }

    //toString
    public String toString(){
        return "["+this.name+":"+this.hiringDate+"|";
    }

    //méthode abstraite
    public abstract String getTitle();
        //return this.getClass().getName();
    
    //méthode abstraite
    public abstract double getWages();
}