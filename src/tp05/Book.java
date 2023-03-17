package tp05;

public class Book{
    private String code;
    private String title;
    private String author;
    private int publicationYear;

    public Book(String code, String title, String author, int publicationYear){
        this.code=code;
        this.title=title;
        this.author=author;
        this.publicationYear=publicationYear;
    }

    public String getCode(){
        return this.code;
    }
    public String getTitle(){
        return this.title;
    }
    public String getAuthor(){
        return this.author;
    }
    public int getPublicationYear(){
        return this.publicationYear;
    }

    public void setCode(String newCode){
        this.code=newCode;
    }
    public void setTitle(String newTitle){
        this.title=newTitle;
    }
    public void setAuthor(String newAuthor){
        this.author=newAuthor;
    }
    public void setPublicationYear(int newPublicationYear){
        this.publicationYear=newPublicationYear;
    }

    public String toString(){
        return "Book n°"+this.code+" : "+this.title+" - written by author: "+this+" and published in "+this.publicationYear+".";
    }

}
 