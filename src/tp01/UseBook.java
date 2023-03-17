package tp01;

class UseBook{
    public static void main(String[] args){
        Book[] biblio = new Book [] {new Book("Edwin A. Abbott","Flatland",1984),new Book("J.K. Rowling" ,"Harry Potter",2001),new Book("J. R. R. Tolkien","Seigneur des anneaux",1954)};
        for (int i=0; i<biblio.length; i+=1){
            System.out.println("- "+biblio[i].getDesc());
        }
    }
}