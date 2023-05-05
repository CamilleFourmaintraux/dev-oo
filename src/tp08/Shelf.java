package tp08;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;

//Classe shelf pour entreposer des produits, que ce soit des produits frais ou des fournitures.
public class Shelf {
    private boolean refrigerated;
    private int capacityMax;
    private ArrayList<IProduct> shelves; 

    //Crée une instance de shelf
    public Shelf(boolean refrigerated, int capacityMax){
        this.refrigerated=refrigerated;
        this.capacityMax=capacityMax;
        this.shelves = new ArrayList<IProduct>();
    }

    public ArrayList<IProduct> getShelves(){
        return this.shelves;
    }

    public boolean isFull(){
        return this.shelves.size()>=this.capacityMax;
    }

    public boolean isEmpty(){
        return this.shelves.isEmpty();
    }

    public boolean isRefrigereted(){
        return this.refrigerated;
    }

    public String toString(){
        return "["+this.refrigerated+" : "+this.capacityMax+" -> "+this.shelves.toString()+"]";
    }

    public boolean add(IProduct p){
        if(p.isPerishable() && this.isRefrigereted() || !p.isPerishable() && !this.isRefrigereted()){
            if(this.isFull()){
                shelves.add(p);
                return true;
            }
        }
        return false;
    }

}