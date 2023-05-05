package tp08;
import java.time.LocalDate;

//Classe de Produit périsable
public class Food implements IProduct, Comparable<Food> {
    private String label;
    private double price;
    private LocalDate bestBeforeDate;
    private static int compteur;

    public Food(String label, double price, LocalDate bestBeforeDate){
        if (label == null){
            label = "refUnknow"+compteur;
            compteur+=1;
        }
        this.label = label;
        this.price = price;
        this.bestBeforeDate = bestBeforeDate;
    }

    public Food(String label, double price){
        this(label,price,LocalDate.now());
    }

    public String getLabel(){
        return this.label;
    }

    public double getPrice(){
        return this.price;
    }

    public LocalDate getBestBeforeDate(){
        return this.bestBeforeDate;
    }

    public boolean isPerishable(){
        return true;
    }

    public String toString(){
        return "["+label+"="+price+" -> before"+bestBeforeDate+"]";
    }

    public boolean isBestBefore(LocalDate aDate){
        return this.bestBeforeDate.isBefore(aDate);
    }

    public int compareTo(Food otherFood){
        return this.bestBeforeDate.compareTo(otherFood.getBestBeforeDate());
    }
}