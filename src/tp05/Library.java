package tp05;
import java.util.ArrayList;

public class Library{
    private ArrayList<Book> catalog;

    public Library(){
        catalog = new ArrayList<Book>();
    }

    ArrayList<Book> getCatalog(){
        return this.catalog;
    }

    Book getBook(String code){
        for(int i=0; i<catalog.size(); i+=1){
            if (catalog.get(i).getCode().equals(code)){
                return catalog.get(i);
            }
        }
        return null;
    }
    
    boolean addBook(Book b){
        return catalog.add(b);
    }

    boolean removeBook(String aCode){
        for(int i=0; i<catalog.size(); i+=1){
            if (catalog.get(i).getCode().equals(aCode)){
                return catalog.remove(i);
            }
        }
        return false;
    }

    boolean removeBook(Book b){
        return catalog.remove(b);
    }

    String toString(){
        String chaine;
        for(int i=0; i<catalog.size(); i+=1){
            chaine+=catalog.get(i).toString();
            chaine+="\n";
        }
        return chaine;
    }
}