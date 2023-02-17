package tp03;

class Card{
    Color color;
    Rank rank;

    Card(Color c, Rank r){
        this.color=c;
        this.rank=r;
    }

    Card(String c, String r){
        this.color=Color.valueOf(c);
        this.rank=Rank.valueOf(r);
    }

    Color getColor(){
        return this.color;
    }

    Rank getRank(){
        return this.rank;
    }

    int compareRank(Card autreCarte){
        return this.rank.ordinal()-autreCarte.rank.ordinal();
    }

    int compareColor(Card autreCarte){
        return this.color.ordinal()-autreCarte.color.ordinal();
    }

    boolean isBefore(Card autreCarte){
        return this.compareColor(autreCarte)<0 && this.compareRank(autreCarte)<0;
    }

    boolean isIncomplete(){
        return (this.color==null || this.rank==null);
    }

    boolean equals(Card autreCarte){
        if (this!=autreCarte) return false;
        if (autreCarte==null) return false;
        if (this.isIncomplete() && !autreCarte.isIncomplete() || !this.isIncomplete() && autreCarte.isIncomplete()) return false;
        if (this.compareRank(autreCarte)!=0 && this.compareColor(autreCarte)!=0) return false;
        return true;
    }

    String tString(){
        return "Couleur : "+this.getColor()+" ; Rang : "+this.getRank();
    }

    public static void main(String args[]){
        Card carte = new Card("SPADE","SEVEN");
        Card autreCarte = new Card("CLUB","NINE");
        System.out.println(carte.tString());
    }



}