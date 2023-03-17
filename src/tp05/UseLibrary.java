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
        ComicBook bd1 = new ComicBook("2TIN","Tintin au tibet", "Hergé",1959,"Hergé");
        ComicBook bd2 = new ComicBook("B&B","Boule et Bill", "M.Rosy",1959,"J.Roba");
        Library bibliotheque = new Library();
        bibliotheque.addBook(l1);
        bibliotheque.addBook(l2);
        bibliotheque.addBook(l3);
        bibliotheque.addBook(l4);
        bibliotheque.addBook(l5);
        bibliotheque.addBook(l6);
        bibliotheque.addBook(bd1);
        bibliotheque.addBook(bd2);
        System.out.println("Specific Book:");
        System.out.println(bibliotheque.getBook("H2G2").toString());
        System.out.println(bibliotheque.toStringLibrary());
        System.out.println("1er emprunt:"+l4.borrow(42));
        System.out.println("2eme emprunt:"+l4.borrow(404));
        System.out.println("3eme emprunt:"+l5.borrow(404));
        System.out.println("4eme emprunt:"+l1.borrow(42));
        System.out.println(bibliotheque.toStringLibrary());
    }   
    
}