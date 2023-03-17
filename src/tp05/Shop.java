package tp05;
import java.util.ArrayList;

public class Shop{
    private ArrayList<Article> catalog;

    public Shop(){
        this.catalog = new ArrayList<Article>();
    }

    public boolean addArticle(Article a){
        return catalog.add(a);
    }

    public String toStringShop(){
        String chaine="Display of the shop: \n";
        for(int i=0; i<catalog.size(); i+=1){
            chaine+=catalog.get(i).toString();
            chaine+=",\n";
        }
        return chaine;
    }
}