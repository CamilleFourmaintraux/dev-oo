package tp06;
import java.time.LocalDate;

public abstract class Salesperson extends Employee{
    private double turnover;
    private static double objective=10000.0;
    
    //Crée une nouvelle instance de ctte classe.
    public Salesperson(String name, LocalDate hiringDate, double turnover){
        super(name, hiringDate);
        this.turnover=turnover;
    }
    //Renvoie l'attrbut turnover de cette instance
    public double getTurnover(){
        return this.turnover;
    }
    //Convertit cette instance en String
    public String toString(){
        return toString()+this.turnover+"|";
    }
    //Vérifie que l'instance à atteint son quota
    public boolean objectiveAchieved(){
        return this.turnover>this.objective;
    }

}