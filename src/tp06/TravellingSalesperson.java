package tp06;
import java.time.LocalDate;

public class TravellingSalesperson extends Salesperson{
    private final static double PERCENTAGE=20;
    private final static int BONUS=800;
    
    public TravellingSalesperson(String name, LocalDate hiringDate){
        super(name, hiringDate,0);
    }
    public String getTitle(){
        return this.getClass().getName();
    }
    public double getWages(){
        return this.getTurnover();
    }

}