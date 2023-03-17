package tp05;

public class Book{
    private String code; //String stockant le code du livre
    private String title; //String stockant le titredu livre
    private String author; //String stockant le nom de l'auteur
    private int publicationYear; //Entier corresondant à la datede la publication
    private int borrower; //entier correspondant à l'ID de l'emprunteur. Si -1, le libre n'est pas emprunté. 

    //Construit un livre à parit des paramètre donnés
    public Book(String code, String title, String author, int publicationYear){
        this.code=code;
        this.title=title;
        this.author=author;
        this.publicationYear=publicationYear;
        this.borrower=-1;
    }

    //Renvoie le code du livre
    public String getCode(){
        return this.code;
    }
    //Renvoie le titre du livre
    public String getTitle(){
        return this.title;
    }
    //Renvoie l'auteur du livre
    public String getAuthor(){
        return this.author;
    }
    //Renvoie la date de publication du livre
    public int getPublicationYear(){
        return this.publicationYear;
    }
    //Modifie le code du livre
    public void setCode(String newCode){
        this.code=newCode;
    }
    //Modifie le titre du livre
    public void setTitle(String newTitle){
        this.title=newTitle;
    }
    //Modifie l'auteur du livre
    public void setAuthor(String newAuthor){
        this.author=newAuthor;
    }
    //Modifie la date de publication du livre
    public void setPublicationYear(int newPublicationYear){
        this.publicationYear=newPublicationYear;
    }
    
    //Converit un livre en String
    public String toString(){
        return "Book ("+this.code+":"+this.title+"->"+this.author+","+this.publicationYear+"),emprunt n°"+this.borrower;
    }

    public boolean borrow(int borrower){
        if (this.isAvailable()){
            this.borrower=borrower;
            return true;
        }else{
            return false;
        }
    }

    public boolean giveBack(){
        if (this.isAvailable()){
            return false;
        }else{
            this.borrower=-1;
            return true;
        }
    }

    public boolean isAvailable(){
        return this.borrower==-1;
    }

}
 