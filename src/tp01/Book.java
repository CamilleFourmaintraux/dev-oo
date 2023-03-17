package tp01;

class Book {
    // class attributes
    String author;
    String title;
    int year;
    // constructor
    Book(String author, String title, int year) {
        this.author = author;
        this.title = title;
        this.year = year;
    }
    // methods
    String getAuthor() {
        return this.author;
    }
    String getTitle() {
        return this.title;
    }
    String getDesc() {
        return (this.title + " écrit par " + this.author + " en "+ this.year + ".");
    }
    public static void main(String[] args){
        Book monLivre = new Book("Edwin A. Abbott","Flatland",1984);
        System.out.println(monLivre.getDesc());
    }
}