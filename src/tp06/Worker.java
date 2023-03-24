package tp06;
import java.time.LocalDate;

public class Worker extends Employee{
    private final static double BY_UNIT=5;
    private int units;
    private static int objective=1000;

    //Crée une nouvelle instance de ctte classe.
    public Worker(String name, LocalDate hiringDate, int units){
        super(name, hiringDate);
        this.units=units;
    }
    //Renvoie la catégorie d'employé 
    public String getTitle(){
        return this.getClass().getName();
    }
    //Renvoie le salaire de l'employé
    public double getWages(){
        return this.units*BY_UNIT;
    }
    //Vérifie que l'instance à atteint son quota
    public boolean objectiveAchieved(){
        return this.units>this.objective;
    }
    //Convertit cette instance en String
    public String toString(){
        return super.toString()+this.units+"|";
    }

}