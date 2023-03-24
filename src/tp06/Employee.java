package tp06;
import java.time.LocalDate;

public abstract class Employee{
    private String name;
    private LocalDate hiringDate;
    
    public Employee(String name, LocalDate hiringDate){
        this.name=name;
        this.hiringDate=hiringDate;
    }

    public String getName(){
        return this.name;
    }

    public String toString(){
        return "["+this.name+":"+this.hiringDate+"|";
    }
    public abstract String getTitle();
        //return this.getClass().getName();
    
    public abstract double getWages();
}