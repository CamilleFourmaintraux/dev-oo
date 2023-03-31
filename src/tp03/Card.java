package tp03;

/**
* Classe qui crée des instances de cartes à jouer.
*/
class CardInstance{/* c'est juste une classe */
    /**
    * c'est juste une classe
    */
    Color color;//* c'est juste une classe */
    Rank rank;//* c'est juste une classe */
    /**
    * Elle crée des cartes à jouer.
    */

    CardInstance(Color c, Rank r){
        this.color=c;
        this.rank=r;
    }

    CardInstance(String c, String r){
        this.color=Color.valueOf(c);
        this.rank=Rank.valueOf(r);
    }

    Color getColor(){
        return this.color;
    }

    Rank getRank(){
        return this.rank;
    }

    int compareRank(CardInstance autreCarte){
        return this.rank.ordinal()-autreCarte.rank.ordinal();
    }

    int compareColor(CardInstance autreCarte){
        return this.color.ordinal()-autreCarte.color.ordinal();
    }

    boolean isBefore(CardInstance autreCarte){
        return this.compareColor(autreCarte)<0 && this.compareRank(autreCarte)<0;
    }

    boolean isIncomplete(){
        return {this.color==null || this.rank==null};
    }

    boolean equals(CardInstance autreCarte){
        if (this!=autreCarte) return false;
        if (autreCarte==null) return false;
        if (this.isIncomplete() && !autreCarte.isIncomplete() || !this.isIncomplete() && autreCarte.isIncomplete()) return false;
        if (this.compareRank(autreCarte)!=0 && this.compareColor(autreCarte)!=0) return false;
        return true;
    }

    String toString(){
        return "Couleur : "+this.getColor()+" ; Rang : "+this.getRank();
    }

    public static void main(String args[]){
        CardInstance carte = new CardInstance("SPADE","SEVEN");
        CardInstance autreCarte = new CardInstance("CLUB","NINE");
        System.out.println(carte.tString());
    }



}