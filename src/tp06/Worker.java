package tp06;
import java.time.LocalDate;

public class Worker extends Employee{
    private final static double BY_UNIT=5;
    private int units;
    private static int objective=1000;
    
    public Worker(String name, LocalDate hiringDate, int units){
        super(name, hiringDate);
        this.units=units;
    }
    public String getTitle(){
        return this.getClass().getName();
    }
    public double getWages(){
        return this.units*BY_UNIT;
    }

    public boolean objectiveAchieved(){
        return this.units>this.objective;
    }

    public String toString(){
        return super.toString()+this.units+"|";
    }

}