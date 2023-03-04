package tp04;
import java.time.LocalDate;

public class Thing{
    private int number;
    private String ref;
    private LocalDate date; //Pas encore compris le fonctionnement de localDate :/
    private int[] numbers;
    private Point origin;
    private static int increment=0;

    public Thing(int numero, String ref, LocalDate date, Point origine, int[] nombres){
        this.number=increment;
        increment+=1;
        this.ref=ref;
        this.date=date;
        this.numbers = nombres;
        this.origin= origine;
    }

    public int getNumber(){
        return this.number;
    }
    public String getRef(){
        return this.ref;
    }
    public LocalDate getDate(){
        return this.date;
    }
    public int[] getNumbers(){
        return this.numbers;
    }
    public Point getOrigin(){
        return this.origin;
    }
}
