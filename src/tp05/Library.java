package tp05;
import java.util.ArrayList;

public class Library{
    private ArrayList<Book> catalog;

    public Library(){
        this.catalog = new ArrayList<Book>();
    }

    public ArrayList<Book> getCatalog(){
        return this.catalog;
    }

    public Book getBook(String code){
        for(int i=0; i<catalog.size(); i+=1){
            if (catalog.get(i).getCode().equals(code)){
                return catalog.get(i);
            }
        }
        return null;
    }
    
    public boolean addBook(Book b){
        return catalog.add(b);
    }

    public boolean addComicBook(ComicBook bd){
        return catalog.add(bd);
    }

    public boolean removeBook(String aCode){
        for(int i=0; i<catalog.size(); i+=1){
            if (catalog.get(i).getCode().equals(aCode)){
                catalog.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean removeBook(Book b){
        return catalog.remove(b);
    }

    public String toStringLibrary(){
        String chaine="Display of the library: \n";
        for(int i=0; i<catalog.size(); i+=1){
            chaine+=catalog.get(i).toString();
            chaine+=",\n";
        }
        return chaine;
    }
}