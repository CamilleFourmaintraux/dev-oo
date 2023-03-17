package tp05;
import java.util.ArrayList;

public class UseLibrary{
    public static void main(String[]args){
        Book l1 = new Book("HP1JKR","Harry Potter", "JK.R",1997);
        Book l2 = new Book("SDA1JRR","Seigneur des anneaux", "JRR.Tolkien",1954);
        Book l3 = new Book("SDA2JRR","Seigneur des anneaux 2", "JRR.Tolkien",1954);
        Book l4 = new Book("H2G2","The Hitchhiker", "D.Adams",1979);
        Book l5 = new Book("FLTL","FlatLand", "E.Abbott",1884);
        Book l6 = new Book("REU","The restaurant at the end of the universe", "D.Adams",1980);
        Library bibliotheque = new Library();
        bibliotheque.addBook(l4);
        bibliotheque.addBook(l5);
        bibliotheque.addBook(l6);
        System.out.println("Specific Book:");
        System.out.println(bibliotheque.getBook("H2G2").toString());
        System.out.println(bibliotheque.toStringLibrary());
    }
    
}