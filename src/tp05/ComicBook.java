package tp05;

public class ComicBook extends Book{
    String illustrator;

    public ComicBook(String code, String title, String author, int publicationYear, String illustrator){
        super(code,title,author,publicationYear);
        this.illustrator=illustrator;
    }
}