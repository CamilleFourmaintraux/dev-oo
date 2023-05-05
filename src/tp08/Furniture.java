package tp08;
import java.time.LocalDate;

//Classe de Produit non-périsable
public class Furniture implements IProduct {
    private String label;
    private double price;
    private static int compteur;
    
    public Furniture(String label, double price){
        if (label == null){
            label = "refUnknow"+compteur;
            compteur+=1;
        }
        this.label = label;
        this.price = price;
    }

    public String getLabel(){
        return this.label;
    }

    public double getPrice(){
        return this.price;
    }

    public String toString(){
        return "["+label+"="+price+"]";
    }
    
    public boolean isPerishable(){
        return false;
    }
}