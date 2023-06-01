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
            for(int u = 0 ; u < this.getShelf(numEtagere).getShelves().size(); u++){
                if(this.getShelf(numEtagere).isRefrigerated() && !this.getShelf(numEtagere).isFull()){
                    this.getShelf(numEtagere).getShelves().add(aStock.get(i));
                }
            }
        }
    }

    public Shelf getShelf(int idShelf){
        return this.shelving.get(idShelf);
    }

    public ArrayList<IProduct> closeBestBeforeDate(int nbDays){
        ArrayList<IProduct> soonPerished = new ArrayList<IProduct>();
        for(int numEtagere = 0 ; numEtagere < shelving.size(); numEtagere++){
            if (this.getShelf(numEtagere).isRefrigerated()){
                for(int i = 0 ; i < this.getShelf(numEtagere).getShelves().size(); i++){
                    if (((Food)(this.getShelf(numEtagere).getShelves().get(i))).isBestBefore(LocalDate.now().plusDays(nbDays))){
                        soonPerished.add(this.getShelf(numEtagere).getShelves().get(i));
                    }
                }
            }
        }
        return soonPerished;
    }
}
 