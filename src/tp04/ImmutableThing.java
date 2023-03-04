package tp04;
import java.time.LocalDate;

public class ImmutableThing{
    Thing chose;

    public ImmutableThing(int numero, String ref, LocalDate date, Point origine, int[] nombres){
        this.chose=new Thing(numero,ref,date,origine,nombres);
    }

    public int getNumber(){
        return this.chose.getNumber();
    }
    public String getRef(){
        return this.chose.getRef();
    }
    public LocalDate getDate(){
        return this.chose.getDate();
    }
    public int[] getNumbers(){
        return this.chose.getNumbers();
    }
    public Point getOrigin(){
        return this.chose.getOrigin();
    }

    public ImmutableThing secure(Thing aThing){
        return new ImmutableThing(aThing.getNumber(),aThing.getRef(),aThing.getDate(),aThing.getOrigin(),aThing.getNumbers());
    }
}
