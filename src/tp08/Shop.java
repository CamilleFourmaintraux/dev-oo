package tp08;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;

//Classe shop pour entreposer des étagères, c'est un ensemble d'étagère qui elles mêmes contiennent un ensemble de produits.
public class Shop {
    private String ShopName;
    private int maxShelves;
    private ArrayList<Shelf> shelving; 
    
    public Shop(ArrayList<Shelf> shelving){
        this.shelving=shelving;
    }

    public Shop(){
        this(new ArrayList<Shelf>());
    }

    public String toString(){
        return "["+this.ShopName+" : "+this.maxShelves+" -> "+this.shelving.toString()+"]";
    }

    public ArrayList<Shelf> getShelving(){
        return this.shelving;
    }

    public void tidy(ArrayList<IProduct> aStock){
        int numEtagere=0;
        for(int i = 0 ; i < aStock.size(); i++){
            while(!this.shelving.get(numEtagere).add(aStock.get(i)) || !(numEtagere>this.maxShelves)){
                numEtagere+=1;
            }
        }
    }

    public ArrayList<IProduct> closeBestBeforeDate(int nbDays){
        ArrayList<IProduct> soonPerished = new ArrayList<IProduct>();
        for(int numEtagere = 0 ; numEtagere < shelving.size(); numEtagere++){
            if (this.shelving.get(numEtagere).isRefrigereted()){
                for(int i = 0 ; i < this.shelving.get(numEtagere).getShelves().size(); i++){
                    if (this.shelving.get(numEtagere).getShelves().get(i).isBefore(LocalDate.now().plusDays(nbDays))){
                        soonPerished.add(this.shelving.get(numEtagere).getShelves().get(i));
                    }
                }
            }
        }
    }
}
 