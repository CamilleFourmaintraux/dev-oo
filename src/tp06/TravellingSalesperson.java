package tp06;
import java.time.LocalDate;

public class TravellingSalesperson extends Salesperson{
    private final static double PERCENTAGE=20;
    private final static int BONUS=800;
    
    //Crée une nouvelle instance de ctte classe.
    public TravellingSalesperson(String name, LocalDate hiringDate){
        super(name, hiringDate,0);
    }
    //Renvoie la catégorie d'employé 
    public String getTitle(){
        return this.getClass().getName();
    }
    //Renvoie le salaire de l'employé
    public double getWages(){
        return this.getTurnover();
    }

}